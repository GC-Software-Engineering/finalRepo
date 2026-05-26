"use client"

import { createContext, useContext, useEffect, useState, ReactNode } from "react"
import { useRouter, usePathname } from "next/navigation"
import type { AuthUser } from "@/lib/types"
import { API_BASE_URL, requestPasswordReset } from "@/lib/api"

interface SignupPayload {
  name: string
  email: string
  password: string
  phone: string
  dateOfBirth: string
  gender: "male" | "female" | ""
}

interface AuthContextType {
  user: AuthUser | null
  isLoading: boolean
  login: (email: string, password: string) => Promise<{ success: boolean; error?: string }>
  signup: (payload: SignupPayload) => Promise<{ success: boolean; error?: string }>
  resetPassword: (email: string) => Promise<{ success: boolean; error?: string }>
  logout: () => void
}

const AuthContext = createContext<AuthContextType | undefined>(undefined)
const PUBLIC_ROUTES = ["/", "/login", "/signup", "/forgot-password"]

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<AuthUser | null>(null)
  const [isLoading, setIsLoading] = useState(true)
  const router = useRouter()
  const pathname = usePathname()

  useEffect(() => {
    const storedUser = localStorage.getItem("biohealth_user")
    if (storedUser) {
      setUser(JSON.parse(storedUser))
    }
    setIsLoading(false)
  }, [])

  useEffect(() => {
    if (!isLoading && !user && !PUBLIC_ROUTES.includes(pathname)) {
      router.push("/login")
    }
  }, [user, isLoading, pathname, router])

 const login = async (
  email: string,
  password: string
): Promise<{ success: boolean; error?: string }> => {
  try {
    const response = await fetch(`${API_BASE_URL}/api/users/login`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        email,
        password,
      }),
    })

    const data : any = await response.json()

    if (response.ok) {
      const userData: AuthUser = {
        id: String(data.userId ?? crypto.randomUUID()),
        email,
        name: data.name,
        phone: "",
        dateOfBirth: "",
        gender: "",
      }

      setUser(userData)
      localStorage.setItem("biohealth_user", JSON.stringify(userData))

      return { success: true }
    }

    return {
      success: false,
      error: "Invalid email or password",
    }
  } catch (error) {
    return {
      success: false,
      error: "Server error",
    }
  }
}

  const signup = async (payload: SignupPayload) => {
  try {
    const response = await fetch(`${API_BASE_URL}/api/users/signup`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(payload),
    });

    const text = await response.text();
    console.log("raw response:", text);

    if (!response.ok) {
      return {
        success: false,
        error: text,
      };
    }

    return { success: true };
  } catch (error) {
    console.log("catch error:", error);
    return {
      success: false,
      error: "network error",
    };
  }
};
  const resetPassword = async (email: string): Promise<{ success: boolean; error?: string }> => {
    try {
      await requestPasswordReset(email)
      return { success: true }
    } catch (error) {
      return { success: false, error: error instanceof Error ? error.message : "Failed to process request" }
    }
  }

  const logout = () => {
    setUser(null)
    localStorage.removeItem("biohealth_user")
    router.push("/login")
  }

  return (
    <AuthContext.Provider value={{ user, isLoading, login, signup, resetPassword, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  const context = useContext(AuthContext)
  if (context === undefined) {
    throw new Error("useAuth must be used within an AuthProvider")
  }
  return context
}
