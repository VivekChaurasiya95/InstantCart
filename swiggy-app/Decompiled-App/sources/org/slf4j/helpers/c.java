package org.slf4j.helpers;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Reporter$TargetChoice f90823a;
    public static final Reporter$Level b;

    static {
        Reporter$TargetChoice reporter$TargetChoice;
        Reporter$Level reporter$Level;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property != null && !property.isEmpty()) {
            int i2 = 0;
            while (true) {
                if (i2 >= 3) {
                    reporter$TargetChoice = Reporter$TargetChoice.Stderr;
                    break;
                } else {
                    if (strArr[i2].equalsIgnoreCase(property)) {
                        reporter$TargetChoice = Reporter$TargetChoice.Stdout;
                        break;
                    }
                    i2++;
                }
            }
        } else {
            reporter$TargetChoice = Reporter$TargetChoice.Stderr;
        }
        f90823a = reporter$TargetChoice;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 == null || property2.isEmpty()) {
            reporter$Level = Reporter$Level.INFO;
        } else if (property2.equalsIgnoreCase("DEBUG")) {
            reporter$Level = Reporter$Level.DEBUG;
        } else if (property2.equalsIgnoreCase("ERROR")) {
            reporter$Level = Reporter$Level.ERROR;
        } else {
            reporter$Level = property2.equalsIgnoreCase("WARN") ? Reporter$Level.WARN : Reporter$Level.INFO;
        }
        b = reporter$Level;
    }

    public static void a(String str) {
        if (Reporter$Level.DEBUG.levelInt >= b.levelInt) {
            c().println("SLF4J(D): ".concat(str));
        }
    }

    public static final void b(String str, Throwable th) {
        c().println("SLF4J(E): ".concat(str));
        c().println("SLF4J(E): Reported exception:");
        th.printStackTrace(c());
    }

    public static PrintStream c() {
        return f90823a.ordinal() != 1 ? System.err : System.out;
    }

    public static void d(String str) {
        if (Reporter$Level.INFO.levelInt >= b.levelInt) {
            c().println("SLF4J(I): ".concat(str));
        }
    }

    public static final void e(String str) {
        if (Reporter$Level.WARN.levelInt >= b.levelInt) {
            c().println("SLF4J(W): " + str);
        }
    }
}
