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
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.ledmington.jformat;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ledmington.jformat.ast.ClassDeclaration;
import com.ledmington.jformat.ast.Node;
import com.ledmington.jformat.ast.SourceFile;
import com.ledmington.jformat.gen.JavaParser.import_declaration;
import com.ledmington.jformat.gen.JavaParser.import_declaration_tail_branch0;
import com.ledmington.jformat.gen.JavaParser.package_declaration;
import com.ledmington.jformat.gen.JavaParser.package_declaration_tail_branch0;
import com.ledmington.jformat.gen.JavaParser.source_file;
import com.ledmington.jformat.gen.JavaParser.source_file_tail_branch0;

/** Class responsible of converting the raw parse tree into a more convenient AST representation. */
public final class Converter {

	private Converter() {}

	/**
	 * Converts the raw parse tree into a more convenient AST representation.
	 *
	 * @param raw The raw parse tree.
	 * @return The AST representation of the raw parse tree.
	 */
	public static Node convert(final com.ledmington.jformat.gen.JavaParser.Node raw) {
		if (raw instanceof final source_file sf) {
			return convertSourceFile(sf);
		}
		throw new IllegalArgumentException(String.format("Expected a prog node but was '%s'.", raw));
	}

	private static SourceFile convertSourceFile(final com.ledmington.jformat.gen.JavaParser.source_file sf) {
		final Optional<String> package_name = convertPackageName(sf);
		return new SourceFile(
				package_name,
				convertImports(sf),
				new ClassDeclaration(sf.n2().n1().literal()));
	}

	private static List<String> convertImports(final com.ledmington.jformat.gen.JavaParser.source_file sf) {
		final List<String> imports = new ArrayList<>();
		com.ledmington.jformat.gen.JavaParser.Node tail = sf.n1().match();
		while (tail != null) {
			final import_declaration imp = ((source_file_tail_branch0) tail).n0();
			final StringBuilder sb = new StringBuilder();
			sb.append(imp.n1().literal());
			com.ledmington.jformat.gen.JavaParser.Node tmp = imp.n2().match();
			while (tmp != null) {
				sb.append('.')
						.append(((import_declaration_tail_branch0) tmp).n1().literal());
				tmp = ((import_declaration_tail_branch0) tmp).n2().match();
			}
			imports.add(sb.toString());
			tail = ((source_file_tail_branch0) tail).n1().match();
		}
		return imports;
	}

	private static Optional<String> convertPackageName(final com.ledmington.jformat.gen.JavaParser.source_file sf) {
		final com.ledmington.jformat.gen.JavaParser.Node pkg = sf.n0().match();
		final Optional<String> package_name;
		if (pkg != null) {
			final StringBuilder sb = new StringBuilder();
			sb.append(((package_declaration) pkg).n1().literal());
			com.ledmington.jformat.gen.JavaParser.Node tmp =
					((package_declaration) pkg).n2().match();
			while (tmp != null) {
				sb.append('.')
						.append(((package_declaration_tail_branch0) tmp).n1().literal());
				tmp = ((package_declaration_tail_branch0) tmp).n2().match();
			}
			package_name = Optional.of(sb.toString());
		} else {
			package_name = Optional.empty();
		}
		return package_name;
	}
}
