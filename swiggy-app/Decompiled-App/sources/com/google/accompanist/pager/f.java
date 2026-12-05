package com.google.accompanist.pager;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final e a(final int i2, m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.k0(1352421093);
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        e eVar = (e) k.c(new Object[0], e.f16595h, new Function0<e>() { // from class: com.google.accompanist.pager.PagerStateKt$rememberPagerState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new e(i2);
            }
        }, i0Var, 72, 4);
        i0Var.s(false);
        return eVar;
    }
}
