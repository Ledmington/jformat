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
package com.ledmington.jformat;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ledmington.jformat.ast.ClassDeclaration;
import com.ledmington.jformat.ast.MethodDeclaration;
import com.ledmington.jformat.ast.Node;
import com.ledmington.jformat.ast.SourceFile;
import com.ledmington.jformat.gen.JavaParser;

/** Entrypoint class for formatting java source code. */
public final class Formatter {

	private Formatter() {}

	/**
	 * Formats a given Java source input.
	 *
	 * @param input Java source code to be formatted.
	 * @return The formatted source code.
	 */
	public static String format(final String input) {
		final JavaParser parser = new JavaParser();
		final com.ledmington.jformat.gen.JavaParser.Node raw = parser.parse(input);
		final Node ast = Converter.convert(raw);
		final String formatted = serialize((SourceFile) ast);
		return formatted;
	}

	private static String serialize(final SourceFile sf) {
		return serialize(sf.pkg()) + serialize(sf.imports()) + serialize(sf.decl());
	}

	private static String serialize(final Optional<String> pkg) {
		return pkg.isPresent() ? "package " + pkg.orElseThrow() + ";\n" : "";
	}

	private static String serialize(final List<String> imports) {
		return imports.stream().map(imp -> "import " + imp + ";\n").collect(Collectors.joining());
	}

	private static String serialize(final ClassDeclaration cd) {
		final StringBuilder sb = new StringBuilder();
		sb.append("class ").append(cd.name()).append(" {");
		if (!cd.methods().isEmpty()) {
			sb.append('\n');
			for (final MethodDeclaration md : cd.methods()) {
				sb.append("    ").append(serialize(md)).append('\n');
			}
		}
		sb.append('}');
		return sb.toString();
	}

	private static String serialize(final MethodDeclaration m) {
		return m.returnType() + " " + m.name() + "() {}";
	}
}
