package in.swiggy.android.perfkit.logging;

import in.swiggy.android.perfkit.jankstats.i;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.sequences.s;
import kotlin.text.Regex;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f61915a = new Regex("[A-Za-z][A-Za-z0-9_]{0,39}");

    public static final a a(a aVar) {
        String strI = b0.I(40, aVar.f61910a);
        String strI2 = b0.I(60, aVar.b);
        String strI3 = b0.I(200, aVar.f61912d);
        Map mapP = p0.p(s.n(s.m(s.f(CollectionsKt.L(aVar.f61913e.entrySet()), new i(2)), new i(3)), 10));
        PerfkitLogLevel perfkitLogLevel = aVar.f61911c;
        Throwable th = aVar.f61914f;
        perfkitLogLevel.getClass();
        return new a(strI, strI2, perfkitLogLevel, strI3, mapP, th);
    }
}
