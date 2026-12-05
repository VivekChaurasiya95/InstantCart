package coil3.svg;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f13853a = new c();

    public final boolean equals(Object obj) {
        if ((obj instanceof c) && (obj instanceof j)) {
            return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(1, coil3.svg.internal.a.class, "parseSvg", "parseSvg(Lokio/BufferedSource;)Lcoil3/svg/Svg;", 1);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
