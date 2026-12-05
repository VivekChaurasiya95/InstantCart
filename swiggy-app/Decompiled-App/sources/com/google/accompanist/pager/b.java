package com.google.accompanist.pager;

import androidx.compose.foundation.lazy.v;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16594a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f16594a = i2;
        this.b = eVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2;
        int i3 = this.f16594a;
        e eVar = this.b;
        switch (i3) {
            case 0:
                ((Boolean) obj).getClass();
                ((w2) eVar.f16600f).setValue(null);
                break;
            default:
                v vVarG = eVar.g();
                if (vVarG != null && (i2 = vVarG.f4273a) != eVar.h()) {
                    ((w2) eVar.b).setValue(Integer.valueOf(i2));
                }
                break;
        }
        return Unit.f87273a;
    }
}
