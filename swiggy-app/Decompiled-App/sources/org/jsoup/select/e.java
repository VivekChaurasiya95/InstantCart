package org.jsoup.select;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90368a;
    public String b;

    public e(String str) {
        this.f90368a = 7;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        boolean z;
        int i2;
        String str;
        org.jsoup.nodes.b bVar;
        int i3;
        String str2;
        boolean z2 = false;
        String str3 = "";
        switch (this.f90368a) {
            case 0:
                return iVar2.l(this.b);
            case 1:
                org.jsoup.nodes.b bVarE = iVar2.e();
                bVarE.getClass();
                ArrayList arrayList = new ArrayList(bVarE.f90268a);
                for (int i4 = 0; i4 < bVarE.f90268a; i4++) {
                    if (!org.jsoup.nodes.b.j(bVarE.b[i4])) {
                        arrayList.add(new org.jsoup.nodes.a(bVarE.b[i4], bVarE.f90269c[i4], bVarE));
                    }
                }
                Iterator it = Collections.unmodifiableList(arrayList).iterator();
                while (it.hasNext()) {
                    if (org.jsoup.internal.a.a(((org.jsoup.nodes.a) it.next()).f90265a).startsWith(this.b)) {
                        return true;
                    }
                }
                return false;
            case 2:
                String str4 = this.b;
                if (iVar2.m()) {
                    org.jsoup.nodes.b bVar2 = iVar2.f90284f;
                    int i5 = bVar2.i("class");
                    String str5 = (i5 == -1 || (str = bVar2.f90269c[i5]) == null) ? "" : str;
                    int length = str5.length();
                    int length2 = str4.length();
                    if (length == 0 || length < length2) {
                        z = false;
                    } else {
                        if (length == length2) {
                            return str4.equalsIgnoreCase(str5);
                        }
                        int i6 = 0;
                        boolean z3 = false;
                        int i7 = 0;
                        while (i6 < length) {
                            if (!Character.isWhitespace(str5.charAt(i6))) {
                                int i8 = i7;
                                z2 = z2;
                                str5 = str5;
                                i2 = i8;
                                str4 = str4;
                                length2 = length2;
                                if (!z3) {
                                    i2 = i6;
                                    z3 = true;
                                }
                            } else if (z3) {
                                if (i6 - i7 == length2) {
                                    boolean zRegionMatches = str5.regionMatches(true, i7, str4, 0, length2);
                                    i2 = i7;
                                    if (zRegionMatches) {
                                        return true;
                                    }
                                } else {
                                    i2 = i7;
                                }
                                z3 = z2;
                            } else {
                                int i9 = i7;
                                z2 = z2;
                                str5 = str5;
                                i2 = i9;
                                str4 = str4;
                                length2 = length2;
                            }
                            i6++;
                            int i10 = i2;
                            str5 = str5;
                            z2 = z2;
                            i7 = i10;
                            length2 = length2;
                            str4 = str4;
                        }
                        int i11 = i7;
                        z = z2;
                        String str6 = str5;
                        String str7 = str4;
                        int i12 = length2;
                        if (z3 && length - i11 == i12) {
                            return str6.regionMatches(true, i11, str7, 0, i12);
                        }
                    }
                } else {
                    z = false;
                }
                return z;
            case 3:
                return org.jsoup.internal.a.a(iVar2.D()).contains(this.b);
            case 4:
                return org.jsoup.internal.a.a(iVar2.G()).contains(this.b);
            case 5:
                iVar2.getClass();
                StringBuilder sbA = org.jsoup.internal.b.a();
                coil3.svg.internal.a.Y(new in.swiggy.dls.dodigitalmenu.databinding.f(sbA), iVar2);
                return org.jsoup.internal.a.a(org.jsoup.internal.b.g(sbA).trim()).contains(this.b);
            case 6:
                String str8 = this.b;
                if (iVar2.m() && (i3 = (bVar = iVar2.f90284f).i("id")) != -1 && (str2 = bVar.f90269c[i3]) != null) {
                    str3 = str2;
                }
                return str8.equals(str3);
            case 7:
                return iVar2.f90281c.b.equals(this.b);
            default:
                return iVar2.f90281c.b.endsWith(this.b);
        }
    }

    public final String toString() {
        switch (this.f90368a) {
            case 0:
                return w.D("[", this.b, "]");
            case 1:
                return w.D("[^", this.b, "]");
            case 2:
                return w.k(CLConstants.DOT_SALT_DELIMETER, this.b);
            case 3:
                return w.D(":containsData(", this.b, ")");
            case 4:
                return w.D(":containsOwn(", this.b, ")");
            case 5:
                return w.D(":contains(", this.b, ")");
            case 6:
                return ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(this.b);
            case 7:
                return this.b;
            default:
                return this.b;
        }
    }
}
