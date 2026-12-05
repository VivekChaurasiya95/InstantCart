package androidx.compose.foundation.lazy.grid;

import com.google.android.exoplayer2.extractor.ts.e0;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3871a;
    public List b;

    public /* synthetic */ w(int i2, List list) {
        this.f3871a = i2;
        this.b = list;
    }

    public e0 a(int i2, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        String str = (String) aVar.b;
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.t(str));
            }
            if (i2 == 21) {
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.g());
            }
            if (i2 == 27) {
                if (c(4)) {
                    return null;
                }
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.p(new in.swiggy.android.mndutils.n(b(aVar)), c(1), c(8)));
            }
            if (i2 == 36) {
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.r(new in.swiggy.android.mndutils.n(b(aVar))));
            }
            if (i2 == 89) {
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.g((List) aVar.f73383c));
            }
            if (i2 != 138) {
                if (i2 == 172) {
                    return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.b(str, 1));
                }
                if (i2 == 257) {
                    return new com.google.android.exoplayer2.extractor.ts.a0(new org.jose4j.jwa.e("application/vnd.dvb.ait"));
                }
                if (i2 == 134) {
                    if (c(16)) {
                        return null;
                    }
                    return new com.google.android.exoplayer2.extractor.ts.a0(new org.jose4j.jwa.e("application/x-scte35"));
                }
                if (i2 != 135) {
                    switch (i2) {
                        case 15:
                            if (c(2)) {
                                return null;
                            }
                            return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.e(false, str));
                        case 16:
                            return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.m(new in.swiggy.android.web.intentChooser.b(b(aVar))));
                        case 17:
                            if (c(2)) {
                                return null;
                            }
                            return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.s(str));
                        default:
                            switch (i2) {
                                case 128:
                                    break;
                                case 129:
                                    break;
                                case 130:
                                    if (!c(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.b(str, 0));
            }
            return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.f(str));
        }
        return new com.google.android.exoplayer2.extractor.ts.v(new com.google.android.exoplayer2.extractor.ts.j(new in.swiggy.android.web.intentChooser.b(b(aVar))));
    }

    public List b(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        String str;
        int i2;
        List list = this.b;
        if (c(32)) {
            return list;
        }
        com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a((byte[]) aVar.f73384d);
        while (aVar2.a() > 0) {
            int iQ = aVar2.q();
            int iQ2 = aVar2.b + aVar2.q();
            if (iQ == 134) {
                ArrayList arrayList = new ArrayList();
                int iQ3 = aVar2.q() & 31;
                for (int i3 = 0; i3 < iQ3; i3++) {
                    String strO = aVar2.o(3, com.google.common.base.i.f22913c);
                    int iQ4 = aVar2.q();
                    boolean z = (iQ4 & 128) != 0;
                    if (z) {
                        i2 = iQ4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i2 = 1;
                    }
                    byte bQ = (byte) aVar2.q();
                    aVar2.B(1);
                    List listSingletonList = z ? Collections.singletonList((bQ & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    n0 n0Var = new n0();
                    n0Var.f18067k = str;
                    n0Var.f18059c = strO;
                    n0Var.C = i2;
                    n0Var.f18069m = listSingletonList;
                    arrayList.add(new o0(n0Var));
                }
                list = arrayList;
            }
            aVar2.A(iQ2);
        }
        return list;
    }

    public boolean c(int i2) {
        return (this.f3871a & i2) != 0;
    }
}
