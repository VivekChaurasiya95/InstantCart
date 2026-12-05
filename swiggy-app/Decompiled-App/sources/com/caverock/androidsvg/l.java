package com.caverock.androidsvg;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CSSParser$Combinator f15790a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f15791c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f15792d = null;

    public l(CSSParser$Combinator cSSParser$Combinator, String str) {
        this.f15790a = null;
        this.b = null;
        this.f15790a = cSSParser$Combinator == null ? CSSParser$Combinator.DESCENDANT : cSSParser$Combinator;
        this.b = str;
    }

    public final void a(String str, CSSParser$AttribOp cSSParser$AttribOp, String str2) {
        if (this.f15791c == null) {
            this.f15791c = new ArrayList();
        }
        this.f15791c.add(new b(str, cSSParser$AttribOp, str2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CSSParser$Combinator cSSParser$Combinator = CSSParser$Combinator.CHILD;
        CSSParser$Combinator cSSParser$Combinator2 = this.f15790a;
        if (cSSParser$Combinator2 == cSSParser$Combinator) {
            sb.append("> ");
        } else if (cSSParser$Combinator2 == CSSParser$Combinator.FOLLOWS) {
            sb.append("+ ");
        }
        String str = this.b;
        if (str == null) {
            str = ComposeSessionReplayConstants.Masking.MASK_CHARACTER;
        }
        sb.append(str);
        ArrayList<b> arrayList = this.f15791c;
        if (arrayList != null) {
            for (b bVar : arrayList) {
                sb.append('[');
                String str2 = bVar.f15756a;
                String str3 = bVar.f15757c;
                sb.append(str2);
                int i2 = a.f15749a[bVar.b.ordinal()];
                if (i2 == 1) {
                    sb.append('=');
                    sb.append(str3);
                } else if (i2 == 2) {
                    sb.append("~=");
                    sb.append(str3);
                } else if (i2 == 3) {
                    sb.append("|=");
                    sb.append(str3);
                }
                sb.append(']');
            }
        }
        ArrayList<d> arrayList2 = this.f15792d;
        if (arrayList2 != null) {
            for (d dVar : arrayList2) {
                sb.append(':');
                sb.append(dVar);
            }
        }
        return sb.toString();
    }
}
