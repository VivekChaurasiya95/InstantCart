package io.ktor.http;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f86190e = new e(ComposeSessionReplayConstants.Masking.MASK_CHARACTER, ComposeSessionReplayConstants.Masking.MASK_CHARACTER, EmptyList.f87280a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86191a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f86192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f86193d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2, List list) {
        this(str + IOUtils.DIR_SEPARATOR_UNIX + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f86192c = str;
        this.f86193d = str2;
    }

    public final String a(String str) {
        str.getClass();
        List list = this.b;
        int i2 = kotlin.collections.a0.i(list);
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        while (true) {
            j jVar = (j) list.get(i3);
            if (kotlin.text.x.q(jVar.f86198a, str, true)) {
                return jVar.b;
            }
            if (i3 == i2) {
                return null;
            }
            i3++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.text.x.q(this.f86192c, eVar.f86192c, true) && kotlin.text.x.q(this.f86193d, eVar.f86193d, true) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f86192c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f86193d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00df  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:58:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a A[LOOP:4: B:40:0x00b7->B:61:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb;
        int length;
        int i2;
        char cCharAt;
        int length2;
        int i3;
        List<j> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.f86191a;
        if (zIsEmpty) {
            return str;
        }
        int length3 = str.length();
        int length4 = 0;
        for (j jVar : list) {
            length4 += jVar.b.length() + jVar.f86198a.length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length3 + length4);
        sb2.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            int i4 = 0;
            while (true) {
                j jVar2 = (j) list.get(i4);
                sb2.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
                sb2.append(jVar2.f86198a);
                sb2.append("=");
                String str2 = jVar2.b;
                Set set = k.f86199a;
                if (str2.length() != 0) {
                    if (str2.length() < 2) {
                        length2 = str2.length();
                        i3 = 0;
                        while (true) {
                            if (i3 < length2) {
                                if (k.f86199a.contains(Character.valueOf(str2.charAt(i3)))) {
                                    sb = new StringBuilder("\"");
                                    length = str2.length();
                                    for (i2 = 0; i2 < length; i2++) {
                                        cCharAt = str2.charAt(i2);
                                        if (cCharAt != '\t') {
                                            sb.append("\\t");
                                        } else if (cCharAt != '\n') {
                                            sb.append("\\n");
                                        } else if (cCharAt != '\r') {
                                            sb.append("\\r");
                                        } else if (cCharAt != '\"') {
                                            sb.append("\\\"");
                                        } else if (cCharAt != '\\') {
                                            sb.append(cCharAt);
                                        } else {
                                            sb.append("\\\\");
                                        }
                                    }
                                    sb.append("\"");
                                    sb2.append(sb.toString());
                                } else {
                                    i3++;
                                }
                            }
                        }
                    } else {
                        if (str2.length() == 0) {
                            com.google.gson.internal.c.u("Char sequence is empty.");
                            return null;
                        }
                        if (str2.charAt(0) == '\"' && kotlin.text.b0.G(str2) == '\"') {
                            int i5 = 1;
                            while (true) {
                                int iQ = StringsKt.Q(str2, '\"', i5, 4);
                                if (iQ != str2.length() - 1) {
                                    int i6 = 0;
                                    for (int i7 = iQ - 1; str2.charAt(i7) == '\\'; i7--) {
                                        i6++;
                                    }
                                    if (i6 % 2 == 0) {
                                        length2 = str2.length();
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < length2) {
                                                if (k.f86199a.contains(Character.valueOf(str2.charAt(i3)))) {
                                                    sb = new StringBuilder("\"");
                                                    length = str2.length();
                                                    while (i2 < length) {
                                                        cCharAt = str2.charAt(i2);
                                                        if (cCharAt != '\t') {
                                                            sb.append("\\t");
                                                        } else if (cCharAt != '\n') {
                                                            sb.append("\\n");
                                                        } else if (cCharAt != '\r') {
                                                            sb.append("\\r");
                                                        } else if (cCharAt != '\"') {
                                                            sb.append("\\\"");
                                                        } else if (cCharAt != '\\') {
                                                            sb.append(cCharAt);
                                                        } else {
                                                            sb.append("\\\\");
                                                        }
                                                    }
                                                    sb.append("\"");
                                                    sb2.append(sb.toString());
                                                } else {
                                                    i3++;
                                                }
                                            }
                                        }
                                    } else {
                                        i5 = iQ + 1;
                                        if (i5 >= str2.length()) {
                                        }
                                    }
                                }
                            }
                        } else {
                            length2 = str2.length();
                            i3 = 0;
                            while (true) {
                                if (i3 < length2) {
                                    if (k.f86199a.contains(Character.valueOf(str2.charAt(i3)))) {
                                        sb = new StringBuilder("\"");
                                        length = str2.length();
                                        while (i2 < length) {
                                            cCharAt = str2.charAt(i2);
                                            if (cCharAt != '\t') {
                                                sb.append("\\t");
                                            } else if (cCharAt != '\n') {
                                                sb.append("\\n");
                                            } else if (cCharAt != '\r') {
                                                sb.append("\\r");
                                            } else if (cCharAt != '\"') {
                                                sb.append("\\\"");
                                            } else if (cCharAt != '\\') {
                                                sb.append(cCharAt);
                                            } else {
                                                sb.append("\\\\");
                                            }
                                        }
                                        sb.append("\"");
                                        sb2.append(sb.toString());
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    sb2.append(str2);
                } else {
                    sb = new StringBuilder("\"");
                    length = str2.length();
                    while (i2 < length) {
                        cCharAt = str2.charAt(i2);
                        if (cCharAt != '\t') {
                            sb.append("\\t");
                        } else if (cCharAt != '\n') {
                            sb.append("\\n");
                        } else if (cCharAt != '\r') {
                            sb.append("\\r");
                        } else if (cCharAt != '\"') {
                            sb.append("\\\"");
                        } else if (cCharAt != '\\') {
                            sb.append(cCharAt);
                        } else {
                            sb.append("\\\\");
                        }
                    }
                    sb.append("\"");
                    sb2.append(sb.toString());
                }
                if (i4 != size) {
                    i4++;
                }
            }
        }
        return sb2.toString();
    }

    public e(String str, List list) {
        list.getClass();
        this.f86191a = str;
        this.b = list;
    }

    public e(String str, String str2, String str3, ArrayList arrayList) {
        this(str3, arrayList);
        this.f86192c = str;
        this.f86193d = str2;
    }
}
