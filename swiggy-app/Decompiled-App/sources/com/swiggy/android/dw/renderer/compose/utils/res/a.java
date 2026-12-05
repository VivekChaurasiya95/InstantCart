package com.swiggy.android.dw.renderer.compose.utils.res;

import androidx.compose.foundation.layout.a2;
import androidx.compose.material.j0;
import androidx.compose.material.l;
import androidx.compose.material.l0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25555a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f25558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f25559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f25560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f25561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f25562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f25563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f25564k;

    public /* synthetic */ a(Function0 function0, q qVar, boolean z, l0 l0Var, z0 z0Var, j0 j0Var, a2 a2Var, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f25555a = 2;
        this.b = function0;
        this.f25558e = qVar;
        this.f25562i = z;
        this.f25556c = l0Var;
        this.f25557d = z0Var;
        this.f25561h = j0Var;
        this.f25559f = a2Var;
        this.f25560g = fVar;
        this.f25563j = i2;
        this.f25564k = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f25555a;
        int i3 = this.f25563j;
        Object obj3 = this.f25560g;
        Object obj4 = this.f25559f;
        Object obj5 = this.f25561h;
        Object obj6 = this.f25557d;
        Object obj7 = this.f25556c;
        Object obj8 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(i3 | 1);
                d.a((in.swiggy.android.widget.dynamic.widget.compose.c) obj8, (String) obj7, (String) obj6, this.f25558e, (p) obj4, (in.swiggy.android.nux.fragments.b) obj3, (String) obj5, this.f25562i, (m) obj, iT, this.f25564k);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = j.t(i3 | 1);
                d.a((in.swiggy.android.widget.dynamic.widget.compose.c) obj8, (String) obj7, (String) obj6, this.f25558e, (p) obj4, (in.swiggy.android.nux.fragments.b) obj3, (String) obj5, this.f25562i, (m) obj, iT2, this.f25564k);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = j.t(i3 | 1);
                l.a((Function0) obj8, this.f25558e, this.f25562i, (l0) obj7, (z0) obj6, (j0) obj5, (a2) obj4, (androidx.compose.runtime.internal.f) obj3, (m) obj, iT3, this.f25564k);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.widget.dynamic.widget.compose.c cVar, String str, String str2, q qVar, p pVar, in.swiggy.android.nux.fragments.b bVar, String str3, boolean z, int i2, int i3, int i4) {
        this.f25555a = i4;
        this.b = cVar;
        this.f25556c = str;
        this.f25557d = str2;
        this.f25558e = qVar;
        this.f25559f = pVar;
        this.f25560g = bVar;
        this.f25561h = str3;
        this.f25562i = z;
        this.f25563j = i2;
        this.f25564k = i3;
    }
}
