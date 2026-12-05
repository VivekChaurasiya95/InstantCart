package com.swiggy.android.dw.schema.properties;

import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26164a;

    public /* synthetic */ g1(int i2) {
        this.f26164a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f26164a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        switch (i2) {
            case 0:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                m1Var.getClass();
                aVar.getClass();
                if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                    return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var, null, null, null, null, 0, null, 0, null, null, null, false, aVar.c(), false, null, 14335);
                }
                return null;
            case 1:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var2.getClass();
                aVar2.getClass();
                if (!(m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                    return null;
                }
                aVar2.b();
                throw null;
            case 2:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var3.getClass();
                aVar3.getClass();
                if (m1Var3 instanceof com.swiggy.android.dw.schema.model.v2.o) {
                    aVar3.b();
                    throw null;
                }
                if (m1Var3 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                    com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var3;
                    if (aVar3.e()) {
                        return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 31);
                    }
                    aVar3.b();
                    throw null;
                }
                if (m1Var3 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                    return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var3, null, null, aVar3.e() ? null : aVar3.f(), null, 0, 27);
                }
                if (!(m1Var3 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                    return null;
                }
                com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var3;
                if (aVar3.e()) {
                    return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 15);
                }
                aVar3.b();
                throw null;
            case 3:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var4.getClass();
                aVar4.getClass();
                if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                    return null;
                }
                aVar4.b();
                throw null;
            case 4:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var5.getClass();
                aVar5.getClass();
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.i) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.o) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.b0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.t0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.w0) {
                    aVar5.b();
                    throw null;
                }
                if (m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    aVar5.b();
                    throw null;
                }
                if (!(m1Var5 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar5.b();
                throw null;
            case 5:
                com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                aVar6.getClass();
                aVar6.b();
                throw null;
            case 6:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var6.getClass();
                aVar7.getClass();
                return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(aVar7.c()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097147));
            case 7:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var7.getClass();
                aVar8.getClass();
                com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var7.b();
                if (aVar8.e()) {
                    return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var7, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2080767));
                }
                aVar8.b();
                throw null;
            case 8:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var8.getClass();
                aVar9.getClass();
                if (m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.i) {
                    aVar9.b();
                    throw null;
                }
                if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                    return null;
                }
                aVar9.b();
                throw null;
            case 9:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var9.getClass();
                aVar10.getClass();
                com.swiggy.android.dw.schema.model.v2.k1 k1VarB2 = m1Var9.b();
                if (aVar10.e()) {
                    return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var9, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2064383));
                }
                aVar10.b();
                throw null;
            case 10:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var10.getClass();
                aVar11.getClass();
                if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                    return null;
                }
                com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var10;
                if (aVar11.e()) {
                    return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 383);
                }
                aVar11.b();
                throw null;
            case 11:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var11.getClass();
                aVar12.getClass();
                if (m1Var11 instanceof com.swiggy.android.dw.schema.model.v2.t0) {
                    aVar12.b();
                    throw null;
                }
                if (!(m1Var11 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                    return null;
                }
                aVar12.b();
                throw null;
            case 12:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var12.getClass();
                aVar13.getClass();
                return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var12, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var12.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, new x7(aVar13.c()), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097143));
            case 13:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var13.getClass();
                aVar14.getClass();
                if (!(m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                    return null;
                }
                aVar14.b();
                throw null;
            case 14:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var14.getClass();
                aVar15.getClass();
                if (!(m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.o)) {
                    return null;
                }
                com.swiggy.android.dw.schema.model.v2.o oVar = (com.swiggy.android.dw.schema.model.v2.o) m1Var14;
                if (aVar15.e()) {
                    return com.swiggy.android.dw.schema.model.v2.o.c(oVar, null, null, null, null, 11);
                }
                aVar15.b();
                throw null;
            case 15:
                com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                m1Var15.getClass();
                aVar16.getClass();
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.i) {
                    return com.swiggy.android.dw.schema.model.v2.i.d((com.swiggy.android.dw.schema.model.v2.i) m1Var15, aVar16.f(), null, null, 6);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.o) {
                    return com.swiggy.android.dw.schema.model.v2.o.c((com.swiggy.android.dw.schema.model.v2.o) m1Var15, aVar16.f(), null, null, null, 14);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                    return com.swiggy.android.dw.schema.model.v2.r.c((com.swiggy.android.dw.schema.model.v2.r) m1Var15, aVar16.f(), null, null, 0, null, null, 62);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.b0) {
                    return com.swiggy.android.dw.schema.model.v2.b0.c((com.swiggy.android.dw.schema.model.v2.b0) m1Var15, aVar16.f(), null, null, 0, null, 30);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                    return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var15, aVar16.f(), null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 510);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                    return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var15, aVar16.f(), null, null, null, 0, 30);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                    return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var15, aVar16.f(), null, null, 6);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.t0) {
                    return com.swiggy.android.dw.schema.model.v2.t0.d((com.swiggy.android.dw.schema.model.v2.t0) m1Var15, aVar16.f(), null, null, 0, 0, 30);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.w0) {
                    return com.swiggy.android.dw.schema.model.v2.w0.c((com.swiggy.android.dw.schema.model.v2.w0) m1Var15, aVar16.f(), null, null, null, 30);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                    return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var15, aVar16.f(), null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32766);
                }
                if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                    return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var15, aVar16.f(), null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16382);
                }
                androidx.work.impl.model.p.j();
                return null;
            case 16:
                StringBuilder sb = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.c cVar = (com.fingerprintjs.android.fingerprint.info_providers.c) obj2;
                sb.getClass();
                cVar.getClass();
                sb.append(cVar.f16443a);
                sb.append('\n');
                sb.append(cVar.b);
                sb.append('\n');
                sb.append(cVar.f16444c);
                sb.append('\n');
                return Unit.f87273a;
            case 17:
                StringBuilder sb2 = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.q qVar = (com.fingerprintjs.android.fingerprint.info_providers.q) obj2;
                sb2.getClass();
                qVar.getClass();
                sb2.append(qVar.f16451a);
                sb2.append('\n');
                sb2.append(qVar.b);
                sb2.append('\n');
                return Unit.f87273a;
            case 18:
                StringBuilder sb3 = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.o oVar2 = (com.fingerprintjs.android.fingerprint.info_providers.o) obj2;
                sb3.getClass();
                oVar2.getClass();
                sb3.append(oVar2.f16450a);
                sb3.append('\n');
                sb3.append(oVar2.b);
                sb3.append('\n');
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                StringBuilder sb4 = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.o oVar3 = (com.fingerprintjs.android.fingerprint.info_providers.o) obj2;
                sb4.getClass();
                oVar3.getClass();
                sb4.append(oVar3.f16450a);
                sb4.append('\n');
                sb4.append(oVar3.b);
                sb4.append('\n');
                return Unit.f87273a;
            case 20:
                StringBuilder sb5 = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.x xVar = (com.fingerprintjs.android.fingerprint.info_providers.x) obj2;
                sb5.getClass();
                xVar.getClass();
                sb5.append(xVar.f16461a);
                sb5.append('\n');
                sb5.append(xVar.b);
                sb5.append('\n');
                return Unit.f87273a;
            case 21:
                StringBuilder sb6 = (StringBuilder) obj;
                com.fingerprintjs.android.fingerprint.info_providers.u uVar = (com.fingerprintjs.android.fingerprint.info_providers.u) obj2;
                sb6.getClass();
                uVar.getClass();
                sb6.append("Package Name     : ".concat(uVar.f16453a));
                sb6.append('\n');
                sb6.append("Version Name     : ".concat(uVar.b));
                sb6.append('\n');
                sb6.append("Version Code     : " + uVar.f16454c);
                sb6.append('\n');
                sb6.append("First Install    : " + uVar.f16455d);
                sb6.append('\n');
                sb6.append("Last Update      : " + uVar.f16456e);
                sb6.append('\n');
                sb6.append("Source Directory : ".concat(uVar.f16457f));
                sb6.append('\n');
                sb6.append("Data Directory   : ".concat(uVar.f16458g));
                sb6.append('\n');
                sb6.append("Target SDK       : " + uVar.f16459h);
                sb6.append('\n');
                sb6.append('\n');
                return Unit.f87273a;
            case 22:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.address.formV2.ui.j.f(null, i0Var, 6);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.h((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.f((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 25:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.dish.dishviewmodels.h0.i(kotlin.collections.a0.j(new in.swiggy.address.requestAddress.data.c("", "Request Address Banner"), new in.swiggy.address.requestAddress.data.e(), in.swiggy.address.requestAddress.data.a.f28385c, new in.swiggy.address.requestAddress.data.f("1", "Home", "123 Main Street, City", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_outlined_16dp), ItemBackground.TOP_ROUNDED, true), new in.swiggy.address.requestAddress.data.f(APIConstants.AUTH_OUTSIDE_PAYU, "Work", "456 Office Park, Business District", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_outlined_16dp), ItemBackground.CENTER, true), new in.swiggy.address.requestAddress.data.f(APIConstants.AUTH_OUTSIDE_PAYU, "Work", "456 Office Park, Business District", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_outlined_16dp), ItemBackground.BOTTOM_ROUNDED, false)), "1", false, new com.google.android.gms.measurement.internal.w(27), true, i0Var2, 25008);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 26:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.address.searchLocation.ui.addressComponent.f.f28672a.invoke(i0Var3, 6);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    com.facebook.internal.x.g(in.swiggy.android.tejas.oldapi.models.cart.d0.STATE_SELECTED, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, androidx.compose.foundation.layout.k.l(nVar, 8.0f, 4.0f), 1, null, 2, false, null, false, null, null, null, i0Var4, 1600950, 0, 8096);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 28:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(nVar, 325.0f), androidx.compose.foundation.shape.g.c(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b);
                    Object objU = i0Var5.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.address.searchLocation.ui.addressComponent.e(1);
                        i0Var5.t0(objU);
                    }
                    in.swiggy.address.ui.editaddressV2.n.b("Harshita's House", (Function0) objU, "", "", qVarD, false, i0Var5, 3510, 32);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (!i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    i0Var6.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g1(int i2, int i3) {
        this.f26164a = i3;
    }
}
