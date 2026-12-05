package androidx.compose.ui.semantics;

import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Comparator {
    public static final i b = new i(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f8222c = new i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f8223d = new i(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8224a;

    public /* synthetic */ i(int i2) {
        this.f8224a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8224a) {
            case 0:
                androidx.compose.ui.geometry.c cVarH = ((t) obj).h();
                androidx.compose.ui.geometry.c cVarH2 = ((t) obj2).h();
                int iCompare = Float.compare(cVarH.f6993a, cVarH2.f6993a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(cVarH.b, cVarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(cVarH.f6995d, cVarH2.f6995d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(cVarH.f6994c, cVarH2.f6994c);
            case 1:
                androidx.compose.ui.geometry.c cVarH3 = ((t) obj).h();
                androidx.compose.ui.geometry.c cVarH4 = ((t) obj2).h();
                int iCompare4 = Float.compare(cVarH4.f6994c, cVarH3.f6994c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(cVarH3.b, cVarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(cVarH3.f6995d, cVarH4.f6995d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(cVarH4.f6993a, cVarH3.f6993a);
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int iCompare7 = Float.compare(((androidx.compose.ui.geometry.c) pair.f87263a).b, ((androidx.compose.ui.geometry.c) pair2.f87263a).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((androidx.compose.ui.geometry.c) pair.f87263a).f6995d, ((androidx.compose.ui.geometry.c) pair2.f87263a).f6995d);
        }
    }
}
