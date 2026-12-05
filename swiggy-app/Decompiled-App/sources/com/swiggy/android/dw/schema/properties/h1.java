package com.swiggy.android.dw.schema.properties;

import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f26174a;

    static {
        final int i2 = 29;
        final int i3 = 11;
        final int i4 = 23;
        final int i5 = 7;
        final int i6 = 18;
        final int i7 = 0;
        final int i8 = 1;
        final int i9 = 2;
        final int i10 = 3;
        final int i11 = 4;
        final int i12 = 5;
        final int i13 = 6;
        final int i14 = 8;
        final int i15 = 9;
        final int i16 = 10;
        final int i17 = 12;
        final int i18 = 13;
        final int i19 = 14;
        final int i20 = 15;
        final int i21 = 16;
        final int i22 = 17;
        final int i23 = 19;
        final int i24 = 20;
        final int i25 = 21;
        final int i26 = 22;
        final int i27 = 24;
        final int i28 = 25;
        final int i29 = 26;
        final int i30 = 27;
        final int i31 = 28;
        f26174a = kotlin.collections.p0.g(new Pair("accessibility", new androidx.compose.foundation.k2(15)), new Pair("alpha", new androidx.compose.foundation.k2(17)), new Pair("analytics", new androidx.compose.foundation.k2(29)), new Pair("aspectRatio", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("behaviours", new g1(5)), new Pair("border", new g1(7)), new Pair("children", new g1(8)), new Pair("clickTarget", new g1(9)), new Pair("contentAlignment", new g1(11)), new Pair("cornerRadius", new androidx.compose.foundation.k2(26)), new Pair("dynamicDataDelegates", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("effects", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i6) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("elevation", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("fallbackImage", new g1(10)), new Pair(ComposeSessionReplayConstants.CSS.HEIGHT, new g1(12)), new Pair("highlights", new g1(13)), new Pair("icon", new g1(14)), new Pair("id", new g1(15)), new Pair("isAllCaps", new androidx.compose.foundation.k2(16)), new Pair("isEllipsized", new androidx.compose.foundation.k2(18)), new Pair("isMutedOnLoad", new androidx.compose.foundation.k2(19)), new Pair("isStrikeThrough", new androidx.compose.foundation.k2(20)), new Pair("isUnderlined", new androidx.compose.foundation.k2(21)), new Pair("isVisible", new androidx.compose.foundation.k2(22)), new Pair("lineColor", new androidx.compose.foundation.k2(23)), new Pair("lineOrientation", new androidx.compose.foundation.k2(24)), new Pair("lineType", new androidx.compose.foundation.k2(25)), new Pair("margin", new androidx.compose.foundation.k2(27)), new Pair("maxLines", new androidx.compose.foundation.k2(28)), new Pair("minHeight", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i7) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("minLines", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i8) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("minWidth", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i9) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("muteUnmuteUiConfig", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("offsetX", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i11) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("offsetY", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i12) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("orientation", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i13) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("padding", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i14) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair(ComposeSessionReplayConstants.CSS.PLACEHOLDER, new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i15) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("playPauseUiConfig", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i16) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("playbackBehavior", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i17) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("ratingType", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i18) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("ratingValue", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i19) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("repeatMode", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i20) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("scaleType", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i21) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("seekBarUIConfig", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i22) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("showOverlayBackdrop", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i23) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("slotId", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i24) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("source", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i25) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("speed", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i26) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("src", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i27) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i28) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("textColor", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i29) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("textSize", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i30) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("thumbnail", new Function2() { // from class: com.swiggy.android.dw.schema.properties.f1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r7v20, types: [com.swiggy.android.dw.schema.properties.c6] */
            /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i31) {
                    case 0:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var.getClass();
                        aVar.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097119));
                    case 1:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var2 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar2 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var2.getClass();
                        aVar2.getClass();
                        if (m1Var2 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, aVar2.e() ? null : Integer.valueOf(aVar2.d()), 0, false, false, false, false, null, null, null, 32703);
                        }
                        return null;
                    case 2:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var3 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar3 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var3.getClass();
                        aVar3.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var3, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var3.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, aVar3.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097135));
                    case 3:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var4 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar4 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var4.getClass();
                        aVar4.getClass();
                        if (!(m1Var4 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar4.b();
                        throw null;
                    case 4:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var5 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar5 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var5.getClass();
                        aVar5.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var5, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var5.b(), aVar5.c(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097150));
                    case 5:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var6 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar6 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var6.getClass();
                        aVar6.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var6, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var6.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar6.c(), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097149));
                    case 6:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var7 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar7 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var7.getClass();
                        aVar7.getClass();
                        if (!(m1Var7 instanceof com.swiggy.android.dw.schema.model.v2.t0)) {
                            return null;
                        }
                        aVar7.b();
                        throw null;
                    case 7:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var8 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar8 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var8.getClass();
                        aVar8.getClass();
                        if (!(m1Var8 instanceof com.swiggy.android.dw.schema.model.v2.e0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.e0 e0Var = (com.swiggy.android.dw.schema.model.v2.e0) m1Var8;
                        if (aVar8.e()) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255);
                        }
                        aVar8.b();
                        throw null;
                    case 8:
                        com.swiggy.android.dw.expression.a aVar9 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar9.getClass();
                        aVar9.b();
                        throw null;
                    case 9:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var9 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar10 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var9.getClass();
                        aVar10.getClass();
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, null, null, 0, null, null, 47);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            com.swiggy.android.dw.schema.model.v2.e0 e0Var2 = (com.swiggy.android.dw.schema.model.v2.e0) m1Var9;
                            if (aVar10.e()) {
                                return com.swiggy.android.dw.schema.model.v2.e0.c(e0Var2, null, null, null, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 495);
                            }
                            aVar10.b();
                            throw null;
                        }
                        if (!(m1Var9 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var = (com.swiggy.android.dw.schema.model.v2.w0) m1Var9;
                        if (aVar10.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var, null, null, null, null, 23);
                        }
                        aVar10.b();
                        throw null;
                    case 10:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var10 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar11 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var10.getClass();
                        aVar11.getClass();
                        if (!(m1Var10 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar11.b();
                        throw null;
                    case 11:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var11 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar12 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var11.getClass();
                        aVar12.getClass();
                        return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var11, com.swiggy.android.dw.schema.model.v2.k1.b(m1Var11.b(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar12.c(), false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2097087));
                    case 12:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var12 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar13 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var12.getClass();
                        aVar13.getClass();
                        if (!(m1Var12 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var = (com.swiggy.android.dw.schema.model.v2.g1) m1Var12;
                        if (aVar13.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH);
                        }
                        aVar13.b();
                        throw null;
                    case 13:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var13 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar14 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var13.getClass();
                        aVar14.getClass();
                        if (m1Var13 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var13, null, null, null, null, aVar14.d(), 15);
                        }
                        return null;
                    case 14:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var14 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar15 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var14.getClass();
                        aVar15.getClass();
                        if (m1Var14 instanceof com.swiggy.android.dw.schema.model.v2.h0) {
                            return com.swiggy.android.dw.schema.model.v2.h0.c((com.swiggy.android.dw.schema.model.v2.h0) m1Var14, null, null, null, aVar15.e() ? null : aVar15.f(), 0, 23);
                        }
                        return null;
                    case 15:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var15 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar16 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var15.getClass();
                        aVar16.getClass();
                        if (m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar16.b();
                            throw null;
                        }
                        if (!(m1Var15 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar16.b();
                        throw null;
                    case 16:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var16 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar17 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var16.getClass();
                        aVar17.getClass();
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            aVar17.b();
                            throw null;
                        }
                        if (m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            aVar17.b();
                            throw null;
                        }
                        if (!(m1Var16 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar17.b();
                        throw null;
                    case 17:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var17 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar18 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var17.getClass();
                        aVar18.getClass();
                        if (!(m1Var17 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        aVar18.b();
                        throw null;
                    case 18:
                        com.swiggy.android.dw.expression.a aVar19 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar19.getClass();
                        aVar19.b();
                        throw null;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var18 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar20 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var18.getClass();
                        aVar20.getClass();
                        if (m1Var18 instanceof com.swiggy.android.dw.schema.model.v2.g1) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c((com.swiggy.android.dw.schema.model.v2.g1) m1Var18, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar20.a(), null, 12287);
                        }
                        return null;
                    case 20:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var19 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar21 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var19.getClass();
                        aVar21.getClass();
                        if (m1Var19 instanceof com.swiggy.android.dw.schema.model.v2.k0) {
                            return com.swiggy.android.dw.schema.model.v2.k0.c((com.swiggy.android.dw.schema.model.v2.k0) m1Var19, null, null, aVar21.f(), 3);
                        }
                        return null;
                    case 21:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var20 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar22 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var20.getClass();
                        aVar22.getClass();
                        if (!(m1Var20 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var2 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var20;
                        if (aVar22.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var2, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16379);
                        }
                        aVar22.b();
                        throw null;
                    case 22:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var21 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar23 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var21.getClass();
                        aVar23.getClass();
                        if (m1Var21 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var21, null, null, null, 0, null, null, aVar23.c(), null, null, 447);
                        }
                        return null;
                    case 23:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var22 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar24 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var22.getClass();
                        aVar24.getClass();
                        com.swiggy.android.dw.schema.model.v2.k1 k1VarB = m1Var22.b();
                        if (aVar24.e()) {
                            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.f(m1Var22, com.swiggy.android.dw.schema.model.v2.k1.b(k1VarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2088959));
                        }
                        aVar24.b();
                        throw null;
                    case 24:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var23 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar25 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var23.getClass();
                        aVar25.getClass();
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.r) {
                            com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) m1Var23;
                            if (aVar25.e()) {
                                return com.swiggy.android.dw.schema.model.v2.r.c(rVar2, null, null, null, 0, null, null, 59);
                            }
                            aVar25.b();
                            throw null;
                        }
                        if (m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.e0) {
                            return com.swiggy.android.dw.schema.model.v2.e0.c((com.swiggy.android.dw.schema.model.v2.e0) m1Var23, null, null, aVar25.f(), 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 507);
                        }
                        if (!(m1Var23 instanceof com.swiggy.android.dw.schema.model.v2.w0)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.w0 w0Var2 = (com.swiggy.android.dw.schema.model.v2.w0) m1Var23;
                        if (aVar25.e()) {
                            return com.swiggy.android.dw.schema.model.v2.w0.c(w0Var2, null, null, null, null, 27);
                        }
                        aVar25.b();
                        throw null;
                    case 25:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var24 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar26 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var24.getClass();
                        aVar26.getClass();
                        if (m1Var24 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var24, null, null, aVar26.e() ? null : new b6(aVar26.f()), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, false, false, false, false, null, null, null, 32763);
                        }
                        return null;
                    case 26:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var25 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar27 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var25.getClass();
                        aVar27.getClass();
                        if (!(m1Var25 instanceof com.swiggy.android.dw.schema.model.v2.a1)) {
                            return null;
                        }
                        aVar27.b();
                        throw null;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var26 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar28 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var26.getClass();
                        aVar28.getClass();
                        if (m1Var26 instanceof com.swiggy.android.dw.schema.model.v2.a1) {
                            return com.swiggy.android.dw.schema.model.v2.a1.c((com.swiggy.android.dw.schema.model.v2.a1) m1Var26, null, null, null, null, aVar28.c(), null, null, 0, false, false, false, false, null, null, null, 32751);
                        }
                        return null;
                    case 28:
                        com.swiggy.android.dw.schema.model.v2.m1 m1Var27 = (com.swiggy.android.dw.schema.model.v2.m1) obj;
                        com.swiggy.android.dw.expression.a aVar29 = (com.swiggy.android.dw.expression.a) obj2;
                        m1Var27.getClass();
                        aVar29.getClass();
                        if (!(m1Var27 instanceof com.swiggy.android.dw.schema.model.v2.g1)) {
                            return null;
                        }
                        com.swiggy.android.dw.schema.model.v2.g1 g1Var3 = (com.swiggy.android.dw.schema.model.v2.g1) m1Var27;
                        if (aVar29.e()) {
                            return com.swiggy.android.dw.schema.model.v2.g1.c(g1Var3, null, null, null, null, 0, null, 0, null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 16375);
                        }
                        aVar29.b();
                        throw null;
                    default:
                        com.swiggy.android.dw.expression.a aVar30 = (com.swiggy.android.dw.expression.a) obj2;
                        ((com.swiggy.android.dw.schema.model.v2.m1) obj).getClass();
                        aVar30.getClass();
                        aVar30.b();
                        throw null;
                }
            }
        }), new Pair("thumbnailDismissalDelay", new g1(0)), new Pair("thumbnailScaleType", new g1(1)), new Pair("tint", new g1(2)), new Pair("typography", new g1(3)), new Pair("viewData", new g1(4)), new Pair(ComposeSessionReplayConstants.CSS.WIDTH, new g1(6)));
    }
}
