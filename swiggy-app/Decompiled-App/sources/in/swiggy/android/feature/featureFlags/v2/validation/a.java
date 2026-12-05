package in.swiggy.android.feature.featureFlags.v2.validation;

import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.sequences.s;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Regex b = new Regex("\\\\\"");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f48755c = new Regex("\\\\{3,}");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f48756d = new Regex("\\{[a-zA-Z_][a-zA-Z0-9_]*\\}");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f48757e = new Regex("(https?://|www\\.)");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Regex f48758f = new Regex("\"\\s*:\\s*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Regex f48759g = new Regex("^-?\\d+(\\.\\d+)?$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Regex f48760h = new Regex("^[a-zA-Z_][a-zA-Z0-9_]*$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Regex f48761i = new Regex("\\{\\s*[a-zA-Z_][a-zA-Z0-9_]*\\s*:");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f48762a;

    public a(c cVar) {
        this.f48762a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX WARN: Code duplicated, block: B:83:0x0127  */
    public final void a(String str, Map map) {
        boolean z;
        boolean zA;
        Collection collection;
        str.getClass();
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str3 == null) {
                collection = EmptyList.f87280a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                String string = StringsKt.u0(str3).toString();
                int length = string.length();
                boolean z2 = false;
                Regex regex = f48761i;
                Regex regex2 = b;
                if (length == 0 || string.length() < 2 || x.x(string, "<", false) || f48759g.f(string) || string.equalsIgnoreCase("true") || string.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) || f48760h.f(string)) {
                    zA = false;
                } else {
                    boolean zA2 = f48757e.a(string);
                    Regex regex3 = f48758f;
                    Regex regex4 = f48756d;
                    if ((zA2 && regex4.a(string)) ? true : s.o(Regex.c(regex4, string)).isEmpty() ? false : !regex3.a(string)) {
                        zA = false;
                    } else {
                        if (x.x(string, "{", false) || x.x(string, "[", false)) {
                            if (!regex.a(string) && !regex3.a(string) && !regex2.a(string)) {
                                int i2 = 0;
                                for (int i3 = 0; i3 < string.length(); i3++) {
                                    char cCharAt = string.charAt(i3);
                                    if (cCharAt == '{' || cCharAt == '}') {
                                        i2++;
                                    }
                                }
                                if (i2 < 2) {
                                    int i4 = 0;
                                    for (int i5 = 0; i5 < string.length(); i5++) {
                                        char cCharAt2 = string.charAt(i5);
                                        if (cCharAt2 == '[' || cCharAt2 == ']') {
                                            i4++;
                                        }
                                    }
                                    if (i4 >= 2) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                                boolean zK = StringsKt.K(string, ":", false);
                                boolean zK2 = StringsKt.K(string, ",", false);
                                if (!z || !zK || !zK2) {
                                    zA = false;
                                }
                            }
                        } else if (!regex2.a(string)) {
                            zA = regex3.a(string);
                        }
                        zA = true;
                    }
                }
                if (zA) {
                    try {
                        if (regex.a(str3)) {
                            arrayList2.add(new b(str2, b0.I(100, str3), JsonIssueType.INVALID_SYNTAX, "JSON has unquoted keys - keys must be quoted strings", str));
                        }
                        if (regex2.a(str3) && x.x(str3, "\"", false) && x.p(str3, "\"", false)) {
                            z2 = true;
                        }
                        if (z2) {
                            arrayList2.add(new b(str2, b0.I(100, str3), JsonIssueType.DOUBLE_STRINGIFIED, "Configuration appears to be double-stringified JSON", str));
                        }
                        if (f48755c.a(str3)) {
                            arrayList2.add(new b(str2, b0.I(100, str3), JsonIssueType.EXCESSIVE_ESCAPING, "Configuration has excessive escape characters", str));
                        }
                        JsonParser.parseString(str3);
                    } catch (JsonSyntaxException e2) {
                        arrayList2.add(new b(str2, b0.I(100, str3), JsonIssueType.INVALID_SYNTAX, w.k("Invalid JSON syntax: ", e2.getMessage()), str, e2));
                    } catch (Exception e3) {
                        arrayList2.add(new b(str2, b0.I(100, str3), JsonIssueType.PARSING_ERROR, w.k("JSON parsing error: ", e3.getMessage()), str, e3));
                    }
                }
                collection = arrayList2;
            }
            arrayList.addAll(collection);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            this.f48762a.b(map.size(), str, arrayList);
            in.swiggy.android.commons.utils.w.o("ConfigJsonValidator", "Found " + arrayList.size() + " JSON validation issues in " + str + " config");
        } catch (Exception e4) {
            in.swiggy.android.commons.utils.w.i("ConfigJsonValidator", "Failed to log malformed JSON issues: " + e4.getMessage(), e4);
        }
    }
}
