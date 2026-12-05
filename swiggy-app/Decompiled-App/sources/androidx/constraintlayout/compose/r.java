package androidx.constraintlayout.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static s a() {
        return new s(Dimension$Companion$fillToConstraints$1.b);
    }

    public static s b() {
        return new s(Dimension$Companion$wrapContent$1.b);
    }

    public static s c(final float f2) {
        return new s(new Function1<x, androidx.constraintlayout.core.state.c>() { // from class: androidx.constraintlayout.compose.Dimension$Companion$value$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                int iS = xVar.f8956f.S(f2);
                androidx.constraintlayout.core.state.c cVar = new androidx.constraintlayout.core.state.c(androidx.constraintlayout.core.state.c.f9084f);
                cVar.f9091d = null;
                cVar.f9090c = iS;
                return cVar;
            }
        });
    }
}
