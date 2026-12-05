package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88367a;

    public h(String str) {
        str.getClass();
        this.f88367a = str;
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.formatter.c a() {
        this.f88367a.getClass();
        return new kotlinx.datetime.internal.format.formatter.a();
    }

    @Override // kotlinx.datetime.internal.format.k
    public final kotlinx.datetime.internal.format.parser.m b() {
        List listA;
        String strSubstring;
        String strSubstring2 = this.f88367a;
        if (strSubstring2.length() == 0) {
            listA = EmptyList.f87280a;
        } else {
            ListBuilder listBuilderB = z.b();
            String strSubstring3 = "";
            if (org.jose4j.keys.a.a(strSubstring2.charAt(0))) {
                int length = strSubstring2.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        strSubstring = strSubstring2;
                        break;
                    }
                    if (!org.jose4j.keys.a.a(strSubstring2.charAt(i2))) {
                        strSubstring = strSubstring2.substring(0, i2);
                        break;
                    }
                    i2++;
                }
                listBuilderB.add(new kotlinx.datetime.internal.format.parser.f(z.c(new kotlinx.datetime.internal.format.parser.a(strSubstring))));
                int length2 = strSubstring2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        strSubstring2 = "";
                        break;
                    }
                    if (!org.jose4j.keys.a.a(strSubstring2.charAt(i3))) {
                        strSubstring2 = strSubstring2.substring(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (strSubstring2.length() > 0) {
                if (org.jose4j.keys.a.a(strSubstring2.charAt(strSubstring2.length() - 1))) {
                    int length3 = strSubstring2.length();
                    while (true) {
                        length3--;
                        if (-1 >= length3) {
                            break;
                        }
                        if (!org.jose4j.keys.a.a(strSubstring2.charAt(length3))) {
                            strSubstring3 = strSubstring2.substring(0, length3 + 1);
                            break;
                        }
                    }
                    listBuilderB.add(new kotlinx.datetime.internal.format.parser.o(strSubstring3));
                    for (int length4 = strSubstring2.length() - 1; -1 < length4; length4--) {
                        if (!org.jose4j.keys.a.a(strSubstring2.charAt(length4))) {
                            strSubstring2 = strSubstring2.substring(length4 + 1);
                            break;
                        }
                    }
                    listBuilderB.add(new kotlinx.datetime.internal.format.parser.f(z.c(new kotlinx.datetime.internal.format.parser.a(strSubstring2))));
                } else {
                    listBuilderB.add(new kotlinx.datetime.internal.format.parser.o(strSubstring2));
                }
            }
            listA = z.a(listBuilderB);
        }
        return new kotlinx.datetime.internal.format.parser.m(listA, EmptyList.f87280a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return Intrinsics.e(this.f88367a, ((h) obj).f88367a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88367a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("ConstantFormatStructure("), this.f88367a, ')');
    }
}
