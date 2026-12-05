package com.swiggy.android.dw.renderer.compose.view.lottie;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.p;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.android.dw.schema.properties.l4;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.q4;
import com.swiggy.android.dw.schema.properties.r4;
import com.swiggy.android.dw.schema.properties.s4;
import defpackage.w;
import in.swiggy.android.dls.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f25640a = new z2(new b());

    public static final void a(h hVar, s4 s4Var, p pVar, int i2, int i3, m mVar, int i4) {
        int i5;
        int i6;
        int i7;
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-409348190);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.i(hVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.i(s4Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.g(pVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 = i2;
            i5 |= i0Var.e(i6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            i6 = i2;
        }
        if ((i4 & 24576) == 0) {
            i7 = i3;
            i5 |= i0Var.e(i7) ? 16384 : 8192;
        } else {
            i7 = i3;
        }
        int i8 = i5;
        if (!i0Var.Z(i8 & 1, (i8 & 9363) != 9362)) {
            i0Var.c0();
        } else if (Intrinsics.e(s4Var, q4.INSTANCE)) {
            i0Var.j0(-1479527130);
            Function0 function0 = (Function0) i0Var.k(f25640a);
            boolean zG = i0Var.g(function0);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = com.google.android.gms.internal.ads.a.c(((a0) function0.invoke()).f7017a, i0Var);
            }
            r.a(androidx.compose.foundation.p.d(n2.f3607c, ((a0) objU).f7017a, androidx.compose.ui.graphics.i0.b), i0Var, 0);
            i0Var.s(false);
        } else if (Intrinsics.e(s4Var, r4.INSTANCE)) {
            i0Var.j0(-1479138948);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i.imagecard_placeholder_light, i0Var, 0), null, n2.f3607c, null, pVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440 | ((i8 << 6) & 57344), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0Var.s(false);
        } else if (s4Var instanceof p4) {
            i0Var.j0(-1478770947);
            com.swiggy.android.dw.renderer.compose.utils.res.d.a(hVar.f25505c, hVar.b(((p4) s4Var).b, i6, i7, i0Var, ((i8 >> 6) & 1008) | ((i8 << 9) & 7168)), null, n2.f3607c, pVar, null, null, false, i0Var, ((i8 << 6) & 57344) | 1772928, 128);
            i0Var = i0Var;
            i0Var.s(false);
        } else if (s4Var instanceof l4) {
            i0Var.j0(-1478253433);
            com.swiggy.android.dw.renderer.compose.utils.res.d.a(hVar.f25505c, "", null, n2.f3607c, pVar, new com.swiggy.android.dw.renderer.compose.utils.res.e(((l4) s4Var).b), null, false, i0Var, ((i8 << 6) & 57344) | 1576368, 128);
            i0Var = i0Var;
            i0Var.s(false);
        } else {
            if (s4Var != null) {
                throw w.y(1753388011, i0Var, false);
            }
            i0Var.j0(-1477810164);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(hVar, s4Var, pVar, i2, i3, i4, 1);
        }
    }
}
