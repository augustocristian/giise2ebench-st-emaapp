"""Seed accounts of EmaApp (the "Datos iniciales" created by emaapp-backend and emaapp-auth)."""
from dataclasses import dataclass


@dataclass(frozen=True)
class Account:
    email: str
    password: str
    name: str
    role: str


USER1 = Account("user1@mail.es", "user1", "Uxue Alonso", "USUARIO")
EMP1 = Account("emp1@mail.es", "emp1", "Emilio Prado", "EMPLEADO")
ADMIN = Account("admin@mail.es", "admin", "Administradora EMA", "ADMIN")
