/*
 * jformat - Java source code formatter
 * Copyright (C) 2026-2026 Filippo Barbari <filippo.barbari@gmail.com>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.ledmington.jformat.ast;

/**
 * Represents a method declaration in the Java source code.
 *
 * @param returnType The name of the return type of the method.
 * @param name The name of the method.
 */
public record MethodDeclaration(String returnType, String name) implements Node {}
