package in.swiggy.android.widget_item_large_dinersone_restaurant.di;

import android.content.Intent;
import android.util.Pair;
import android.view.View;
import androidx.activity.compose.i;
import androidx.activity.e;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.navigation3.runtime.f;
import androidx.savedstate.serialization.d;
import com.caverock.androidsvg.k1;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.clusterwidget.n;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.DisplayType;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AnalyticsDataModel;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static int A(float f2, float f3) {
        float f4 = b.DEFAULT_ASPECT_RATIO;
        if (f3 <= b.DEFAULT_ASPECT_RATIO || f2 < b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        if (f2 > f3) {
            return 5;
        }
        float f5 = (5.0f / f3) * f2;
        float f6 = f5 % 1.0f;
        if (f6 < 0.25f) {
            float f7 = f5 - f6;
            if (f7 >= b.DEFAULT_ASPECT_RATIO) {
                f4 = f7;
            }
        } else {
            float f8 = (f5 - f6) + 1.0f;
            f4 = f8 <= 5.0f ? f8 : 5.0f;
        }
        return c.b(f4);
    }

    public static final f B(ComposeHostRoute[] composeHostRouteArr, m mVar) {
        Object[] objArr = new Object[0];
        androidx.navigation3.runtime.serialization.a aVar = new androidx.navigation3.runtime.serialization.a(new androidx.navigation3.runtime.serialization.b(0), 0);
        i0 i0Var = (i0) mVar;
        boolean zI = i0Var.i(composeHostRouteArr);
        Object objU = i0Var.U();
        if (zI || objU == l.f6605a) {
            objU = new e(composeHostRouteArr, 23);
            i0Var.t0(objU);
        }
        Function0 function0 = (Function0) objU;
        d dVar = d.f11960c;
        return (f) k.c(Arrays.copyOf(objArr, 0), new androidx.work.impl.model.e(1, new androidx.compose.foundation.contextmenu.f(9, aVar, dVar), new i(26, aVar, dVar)), function0, i0Var, 384, 0);
    }

    public static final int C(BusinessLine businessLine) {
        businessLine.getClass();
        return in.swiggy.android.clusterwidget.masthead.c.f31243a[businessLine.ordinal()] == 1 ? n.dineout_search_bottom_margin : n.default_search_bottom_margin;
    }

    public static final CKToolTipType D(ItemBadgeType itemBadgeType) {
        itemBadgeType.getClass();
        int i2 = in.swiggy.dls.im.componentkit.items.tooltip.d.f84154a[itemBadgeType.ordinal()];
        if (i2 == 1) {
            return CKToolTipType.HANDPICKED;
        }
        if (i2 != 2) {
            return i2 != 3 ? CKToolTipType.NONE : CKToolTipType.SWITCH;
        }
        return CKToolTipType.GOURMET;
    }

    public static final AdditionalInfo E(AdditionalInfoData additionalInfoData, j jVar, Function0 function0) {
        HalfCardDisplayType halfCardDisplayType;
        String str;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        ArrayList arrayList;
        String screenName;
        String impressionObjectName;
        String clickObjectName;
        String value;
        String context;
        AnalyticsData analytics;
        AnalyticsData analytics2;
        AnalyticsData analytics3;
        AnalyticsData analytics4;
        AnalyticsData analytics5;
        List<ContentBlockV2> contentBlock;
        String str2;
        String str3;
        Iterator it;
        CtaMetaInfo meta;
        CTA cta;
        CTA cta2;
        CTA cta3;
        CTA cta4;
        String str4 = "https://media-assets.swiggy.com/swiggy/image/upload/";
        String text = (additionalInfoData == null || (cta4 = additionalInfoData.getCta()) == null) ? null : cta4.getText();
        if (!com.google.android.play.core.appupdate.b.v0(text)) {
            text = null;
        }
        if (text != null) {
            function0.invoke();
        }
        DoTextInfoV2 doTextInfoV2C = g0.c(additionalInfoData != null ? additionalInfoData.getTitle() : null);
        DoTextInfoV2 doTextInfoV2C2 = g0.c(additionalInfoData != null ? additionalInfoData.getSubTitle() : null);
        DisplayType displayType = additionalInfoData != null ? additionalInfoData.getDisplayType() : null;
        int i2 = displayType == null ? -1 : in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.j.f58550a[displayType.ordinal()];
        if (i2 == 1) {
            halfCardDisplayType = HalfCardDisplayType.DISPLAY_TYPE_FULL_WIDTH_CONTENT;
        } else if (i2 != 2) {
            halfCardDisplayType = (i2 == 3 || i2 != 4) ? HalfCardDisplayType.DISPLAY_TYPE_INVALID : HalfCardDisplayType.DISPLAY_TYPE_INVALID;
        } else {
            halfCardDisplayType = HalfCardDisplayType.DISPLAY_TYPE_MX2;
        }
        HalfCardDisplayType halfCardDisplayType2 = halfCardDisplayType;
        String type = additionalInfoData != null ? additionalInfoData.getType() : null;
        CtaBlock ctaBlock = new CtaBlock((additionalInfoData == null || (cta2 = additionalInfoData.getCta()) == null) ? null : cta2.getText(), (additionalInfoData == null || (cta3 = additionalInfoData.getCta()) == null) ? null : cta3.getLink(), (additionalInfoData == null || (cta = additionalInfoData.getCta()) == null) ? null : cta.getType(), null);
        String str5 = "";
        if (additionalInfoData == null || (contentBlock = additionalInfoData.getContentBlock()) == null) {
            str = "";
            doTextInfoV2 = doTextInfoV2C;
            doTextInfoV3 = doTextInfoV2C2;
            arrayList = null;
        } else {
            List<ContentBlockV2> list = contentBlock;
            int i3 = 10;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ContentBlockV2 contentBlockV2 = (ContentBlockV2) it2.next();
                DoTextInfoV2 doTextInfoV2C3 = g0.c(contentBlockV2.getText());
                DoTextInfoV2 doTextInfoV2C4 = g0.c(contentBlockV2.getSubText());
                List<TextInfoV2> textInfoList = contentBlockV2.getTextInfoList();
                ArrayList arrayList3 = new ArrayList(b0.q(textInfoList, i3));
                Iterator<T> it3 = textInfoList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(g0.c((TextInfoV2) it3.next()));
                }
                CTA cta5 = contentBlockV2.getCta();
                String link = cta5 != null ? cta5.getLink() : null;
                CTA cta6 = contentBlockV2.getCta();
                String text2 = cta6 != null ? cta6.getText() : null;
                CTA cta7 = contentBlockV2.getCta();
                String type2 = cta7 != null ? cta7.getType() : null;
                CTA cta8 = contentBlockV2.getCta();
                String ctaImage = (cta8 == null || (meta = cta8.getMeta()) == null) ? null : meta.getCtaImage();
                DoTextInfoV2 doTextInfoV4 = doTextInfoV2C;
                in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, BusinessLine.Dineout, null, null, false, false, 958);
                if (ctaImage == null) {
                    ctaImage = str5;
                }
                DoTextInfoV2 doTextInfoV5 = doTextInfoV2C2;
                try {
                    if (StringsKt.K(ctaImage, str4, false)) {
                        it = it2;
                        try {
                            str2 = str4;
                            str3 = str5;
                            try {
                                ctaImage = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(ctaImage, str4, str5, false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            str2 = str4;
                            str3 = str5;
                        }
                    } else {
                        str2 = str4;
                        str3 = str5;
                        it = it2;
                    }
                } catch (Exception unused3) {
                }
                arrayList2.add(new in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2(doTextInfoV2C3, doTextInfoV2C4, arrayList3, new CtaBlock(text2, link, type2, aVarA.b(-1, -1, ctaImage))));
                doTextInfoV2C2 = doTextInfoV5;
                it2 = it;
                str4 = str2;
                str5 = str3;
                doTextInfoV2C = doTextInfoV4;
                i3 = 10;
            }
            str = str5;
            doTextInfoV2 = doTextInfoV2C;
            doTextInfoV3 = doTextInfoV2C2;
            arrayList = arrayList2;
        }
        if (additionalInfoData == null || (analytics5 = additionalInfoData.getAnalytics()) == null || (screenName = analytics5.getScreenName()) == null) {
            screenName = str;
        }
        if (additionalInfoData == null || (analytics4 = additionalInfoData.getAnalytics()) == null || (impressionObjectName = analytics4.getImpressionObjectName()) == null) {
            impressionObjectName = str;
        }
        if (additionalInfoData == null || (analytics3 = additionalInfoData.getAnalytics()) == null || (clickObjectName = analytics3.getClickObjectName()) == null) {
            clickObjectName = str;
        }
        if (additionalInfoData == null || (analytics2 = additionalInfoData.getAnalytics()) == null || (value = analytics2.getValue()) == null) {
            value = str;
        }
        if (additionalInfoData == null || (analytics = additionalInfoData.getAnalytics()) == null || (context = analytics.getContext()) == null) {
            context = str;
        }
        return new AdditionalInfo(doTextInfoV2, doTextInfoV3, arrayList, halfCardDisplayType2, ThemeType.DEFAULT, new AnalyticsDataModel(screenName, impressionObjectName, clickObjectName, value, context), ctaBlock, type);
    }

    public static Pair F(RandomAccessFile randomAccessFile, int i2) throws IOException {
        int i3;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i2, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        G(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i4 = iCapacity - 22;
            int iMin = Math.min(i4, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
            int i5 = 0;
            while (true) {
                if (i5 >= iMin) {
                    i3 = -1;
                    break;
                }
                i3 = i4 - i5;
                if (byteBufferAllocate.getInt(i3) == 101010256 && ((char) byteBufferAllocate.getShort(i3 + 20)) == i5) {
                    break;
                }
                i5++;
            }
        } else {
            i3 = -1;
            break;
        }
        if (i3 == -1) {
            return null;
        }
        byteBufferAllocate.position(i3);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i3)));
    }

    public static void G(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        com.google.gson.internal.c.t("ByteBuffer byte order must be little endian");
    }

    public static final void a(final in.swiggy.android.feature.vegmode.k kVar, final View view, m mVar, int i2) {
        coil.compose.j jVarI;
        androidx.compose.ui.n nVar;
        Object obj;
        boolean z;
        androidx.compose.ui.n nVar2;
        androidx.compose.ui.n nVar3;
        int i3;
        String str = kVar.f50590c;
        view.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(429756221);
        int i4 = i2 | (i0Var.i(kVar) ? 4 : 2) | (i0Var.i(view) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            ArrayList arrayList = kVar.f50591d;
            if (str.length() > 0) {
                i0Var.j0(678874101);
                jVarI = coil.compose.b.i(str, com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.brown_placeholder_composer, i0Var, 0), i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-429544544);
                i0Var.s(false);
                jVarI = null;
            }
            q qVarM = androidx.compose.foundation.layout.k.m(32.0f, b.DEFAULT_ASPECT_RATIO, 2, p.d(n2.f3607c, androidx.compose.ui.graphics.i0.c(2567046668L), androidx.compose.ui.graphics.i0.b));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar4);
            i0Var.n0();
            coil.compose.j jVar = jVarI;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            q qVarM2 = androidx.compose.foundation.layout.k.m(28.0f, b.DEFAULT_ASPECT_RATIO, 2, p.d(nVar4, androidx.compose.ui.graphics.i0.c(4294967295L), androidx.compose.foundation.shape.g.b(20.0f)));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            if (jVar == null) {
                i0Var.j0(-1144631452);
                z = false;
                i0Var.s(false);
                nVar = nVar4;
                obj = null;
            } else {
                i0Var.j0(-1144631451);
                nVar = nVar4;
                obj = null;
                p.a(jVar, "Disable Veg Mode", n2.o(androidx.compose.foundation.layout.k.o(nVar, b.DEFAULT_ASPECT_RATIO, 26.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13), 52.0f).then(new b1(androidx.compose.ui.b.n)), null, null, b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                z = false;
                i0Var.s(false);
            }
            androidx.compose.ui.n nVar5 = nVar;
            com.facebook.internal.x.g(kVar.f50589a, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGH_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(nVar, b.DEFAULT_ASPECT_RATIO, 6.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1576368, 0, 8080);
            com.facebook.internal.x.g(kVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.o(nVar5, b.DEFAULT_ASPECT_RATIO, 4.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1576368, 0, 8080);
            i0Var = i0Var;
            final int i5 = 0;
            final in.swiggy.android.feature.vegmode.j jVar2 = (in.swiggy.android.feature.vegmode.j) CollectionsKt.W(0, r17);
            w0 w0Var = l.f6605a;
            if (jVar2 == null) {
                i0Var.j0(-1143334784);
                i0Var.s(false);
                nVar2 = nVar5;
            } else {
                i0Var.j0(-1143334783);
                nVar2 = nVar5;
                q qVarO = androidx.compose.foundation.layout.k.o(nVar2, b.DEFAULT_ASPECT_RATIO, 30.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13);
                o oVar = new o(null);
                String str2 = jVar2.f50586a;
                ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                boolean zI = i0Var.i(view) | i0Var.i(kVar) | i0Var.g(jVar2);
                Object objU = i0Var.U();
                if (zI || objU == w0Var) {
                    objU = new Function0() { // from class: in.swiggy.android.feature.vegmode.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i5;
                            j jVar3 = jVar2;
                            k kVar2 = kVar;
                            View view2 = view;
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                    kVar2.f50593f.invoke(jVar3);
                                    kVar2.f50594g.invoke();
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                    kVar2.f50593f.invoke(jVar3);
                                    kVar2.f50594g.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                }
                in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, in.swiggy.android.dls.compose.superbutton.j.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1536), qVarO, null, null, null, null, i0Var, 48, 60);
                i0Var = i0Var;
                i0Var.s(false);
            }
            boolean z2 = true;
            char c2 = 1;
            final in.swiggy.android.feature.vegmode.j jVar3 = (in.swiggy.android.feature.vegmode.j) CollectionsKt.W(1, arrayList);
            if (jVar3 == null) {
                i0Var.j0(-1142192186);
                i0Var.s(false);
                i3 = 0;
                nVar3 = nVar2;
            } else {
                i0Var.j0(-1142192185);
                String str3 = jVar3.f50586a;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                TextColor textColor = TextColor.COLOR_POSITIVE;
                q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar2, b.DEFAULT_ASPECT_RATIO, 16.0f, b.DEFAULT_ASPECT_RATIO, 22.0f, 5), 1.0f);
                androidx.compose.foundation.interaction.l lVar = new androidx.compose.foundation.interaction.l();
                boolean zI2 = i0Var.i(view) | i0Var.i(kVar) | i0Var.g(jVar3);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    final char c3 = c2 == true ? 1 : 0;
                    objU2 = new Function0() { // from class: in.swiggy.android.feature.vegmode.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = c3;
                            j jVar4 = jVar3;
                            k kVar2 = kVar;
                            View view2 = view;
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                    kVar2.f50593f.invoke(jVar4);
                                    kVar2.f50594g.invoke();
                                    break;
                                default:
                                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                    kVar2.f50593f.invoke(jVar4);
                                    kVar2.f50594g.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU2);
                }
                i0 i0Var2 = i0Var;
                nVar3 = nVar2;
                i3 = 0;
                com.facebook.internal.x.g(str3, textStyleV2, textColor, p.i(qVarE, lVar, null, false, null, null, (Function0) objU2, 28), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 432, 0, 8144);
                i0Var = i0Var2;
                i0Var.s(false);
                z2 = true;
            }
            i0Var.s(z2);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_sheet_cross, i0Var, i3);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.cd_close);
            q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c), b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, b.DEFAULT_ASPECT_RATIO, 9);
            androidx.compose.foundation.interaction.l lVar2 = new androidx.compose.foundation.interaction.l();
            boolean zI3 = i0Var.i(kVar);
            Object objU3 = i0Var.U();
            if (zI3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.feature.landing.service.a(kVar, 13);
                i0Var.t0(objU3);
            }
            p.a(cVarA0, strA, p.i(qVarO2, lVar2, null, false, null, null, (Function0) objU3, 28), null, null, b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.f7007c, 5), i0Var, 1572872, 56);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(kVar, view, i2, 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final in.swiggy.android.compose.instamart.print.composable.common.h hVar, m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        in.swiggy.android.compose.instamart.print.composable.common.c cVar = hVar.f33547d;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1585145734);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 0;
        Object[] objArr = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.compose.instamart.print.composable.common.c cVar2 = hVar.f33548e;
            if (cVar == null && cVar2 == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.compose.instamart.print.composable.common.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i4;
                            int i7 = i2;
                            h hVar2 = hVar;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.b(hVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                                default:
                                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.b(hVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                q qVarO = androidx.compose.foundation.layout.k.o(nVar, b.DEFAULT_ASPECT_RATIO, 16.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13);
                a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0((boolean) (objArr == true ? 1 : 0))), androidx.compose.ui.b.n, i0Var, 54);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
                w wVar = w.f44519a;
                in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
                in.swiggy.android.dls.compose.superbutton.a aVar = in.swiggy.android.dls.compose.superbutton.a.f44472c;
                in.swiggy.android.dls.compose.superbutton.k kVar = in.swiggy.android.dls.compose.superbutton.k.b;
                if (cVar == null) {
                    i0Var.j0(551306386);
                } else {
                    i0Var.j0(551306387);
                    in.swiggy.android.instamart_widgets.di.b.i(new y(new o(null), kVar, aVar, eVar, wVar, rVar, ButtonElevationConfig.OFF, cVar.f33540a, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, cVar.b, 1536), n2.u(b.DEFAULT_ASPECT_RATIO, 288.0f, 1, n2.e(nVar, 0.8f)), null, null, null, null, i0Var, 48, 60);
                }
                i0Var.s(false);
                if (cVar2 == null) {
                    i0Var.j0(552108139);
                } else {
                    i0Var.j0(552108140);
                    in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, kVar, aVar, eVar, wVar, rVar, ButtonElevationConfig.OFF, cVar2.f33540a, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, cVar2.b, 1536), null, null, null, null, null, i0Var, 0, 62);
                }
                i0Var.s(false);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.compose.instamart.print.composable.common.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    int i7 = i2;
                    h hVar2 = hVar;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.b(hVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                        default:
                            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.b(hVar2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void c(in.swiggy.android.compose.instamart.print.composable.common.f fVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1761427896);
        int i3 = (i0Var.g(fVar) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarO = androidx.compose.foundation.layout.k.o(n2.i(b.DEFAULT_ASPECT_RATIO, 188.0f, 1, n2.e(new b1(androidx.compose.ui.b.n), 0.8f)), b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            boolean z = fVar instanceof in.swiggy.android.compose.instamart.print.composable.common.d;
            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.b;
            if (z) {
                i0Var.j0(-1211669300);
                p.a(com.google.android.play.core.appupdate.b.A0(((in.swiggy.android.compose.instamart.print.composable.common.d) fVar).f33541a, i0Var, 0), null, qVarO, null, nVar, b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else {
                if (!(fVar instanceof in.swiggy.android.compose.instamart.print.composable.common.e)) {
                    throw defpackage.w.y(515101963, i0Var, false);
                }
                i0Var.j0(-1211340452);
                coil.compose.l.a(((in.swiggy.android.compose.instamart.print.composable.common.e) fVar).f33542a, null, qVarO, null, null, nVar, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(fVar, i2, 7);
        }
    }

    public static final void d(in.swiggy.android.compose.instamart.print.composable.common.h hVar, q qVar, m mVar, int i2) {
        q qVar2;
        boolean z;
        androidx.compose.ui.n nVar;
        String str = hVar.b;
        String str2 = hVar.f33545a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1909764835);
        int i3 = i2 | (i0Var.g(hVar) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarM = androidx.compose.foundation.layout.k.m(b.DEFAULT_ASPECT_RATIO, 20.0f, 1, f2.g(n2.f3607c, f2.f(i0Var), true));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            c(hVar.f33546c, i0Var, 6);
            int length = str2.length();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (length > 0) {
                i0Var.j0(-220906797);
                z = false;
                nVar = nVar2;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.e(nVar2, 0.8f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
                i0Var = i0Var;
            } else {
                z = false;
                nVar = nVar2;
                i0Var.j0(-223997559);
            }
            i0Var.s(z);
            if (str.length() > 0) {
                i0Var.j0(-220531821);
                com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 0.8f), b.DEFAULT_ASPECT_RATIO, 4.0f, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            } else {
                i0Var.j0(-223997559);
            }
            i0Var.s(z);
            b(hVar, i0Var, i3 & 14);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(hVar, qVar2, i2, 20);
        }
    }

    public static final void e(in.swiggy.android.accounts.components.data.footer.g gVar, q qVar, Haptic haptic, m mVar, int i2) {
        q qVar2;
        Haptic haptic2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1320257736);
        int i3 = i2 | (i0Var.g(gVar) ? 4 : 2) | 432;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Haptic haptic3 = Haptic.Weak;
            String str = gVar.b;
            String str2 = gVar.f29292c;
            String str3 = gVar.f29293d;
            Function0 function0 = gVar.f29294e;
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.a(androidx.compose.foundation.layout.k.m(16.0f, b.DEFAULT_ASPECT_RATIO, 2, nVar), new in.swiggy.android.accounts.components.data.footer.c(Integer.valueOf(in.swiggy.android.composer.c.ic_error_filled), str, str2, str3, function0), haptic3, i0Var, 384);
            haptic2 = haptic3;
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j((in.swiggy.android.accounts.dataModel.d) gVar, qVar2, haptic2, i2, 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final int i2, final Function1 function1, q qVar, int i3, m mVar, final int i4, final int i5) {
        q qVar2;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        final q qVar3;
        final int i8;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        h1 h1VarW;
        h1 h1VarW2;
        Object objU;
        Object obj;
        Object obj2;
        h1 h1Var;
        Integer num;
        int iIntValue;
        boolean zG;
        Object obj3;
        Function0 function0;
        int i9;
        int i10;
        int i11;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1022971070);
        int i12 = (i0Var.e(i2) ? 4 : 2) | i4 | (i0Var.i(function1) ? 32 : 16);
        int i13 = i5 & 4;
        if (i13 == 0) {
            if ((i4 & 384) == 0) {
                qVar2 = qVar;
                i12 |= i0Var.g(qVar2) ? 256 : 128;
            }
            i6 = i12 | 3072;
            i7 = 0;
            z = true;
            if ((i6 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i6 & 1, z2)) {
                nVar = androidx.compose.ui.n.b;
                if (i13 != 0) {
                    qVar2 = nVar;
                }
                h1VarW = t.w(Integer.valueOf(i2), i0Var);
                h1VarW2 = t.w(function1, i0Var);
                objU = i0Var.U();
                obj = l.f6605a;
                obj2 = objU;
                if (objU == obj) {
                    Object objP = t.p(null);
                    i0Var.t0(objP);
                    obj2 = objP;
                }
                h1Var = (h1) obj2;
                num = (Integer) h1Var.getValue();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = i2;
                }
                zG = i0Var.g(h1VarW) | i0Var.g(h1VarW2);
                Object objU2 = i0Var.U();
                obj3 = objU2;
                if (zG || objU2 == obj) {
                    Object cVar = new in.swiggy.android.rating.compose.common.c(h1Var, h1VarW, h1VarW2);
                    i0Var.t0(cVar);
                    obj3 = cVar;
                }
                q qVarA = f0.a(qVar2, 5, (PointerInputEventHandler) obj3);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false ? 1 : 0)), androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
                g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-628333917);
                i9 = 0;
                i10 = 5;
                while (i9 < i10) {
                    i9++;
                    if (i9 <= iIntValue) {
                        i11 = in.swiggy.android.rating.compose.common.a.rating_star_filled;
                    } else {
                        i11 = in.swiggy.android.rating.compose.common.a.rating_star;
                    }
                    p.a(com.google.android.play.core.appupdate.b.A0(i11, i0Var, i7), null, n2.o(nVar, 24.0f), null, null, b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    i7 = i7;
                    iIntValue = iIntValue;
                    i10 = i10;
                    z = true;
                    nVar = nVar;
                }
                i0Var.s(i7);
                i0Var.s(true);
                qVar3 = qVar2;
                i8 = i10;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i8 = i3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.rating.compose.common.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.f(i2, function1, qVar3, i8, (m) obj4, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 384;
        qVar2 = qVar;
        i6 = i12 | 3072;
        i7 = 0;
        z = true;
        if ((i6 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i6 & 1, z2)) {
            nVar = androidx.compose.ui.n.b;
            if (i13 != 0) {
                qVar2 = nVar;
            }
            h1VarW = t.w(Integer.valueOf(i2), i0Var);
            h1VarW2 = t.w(function1, i0Var);
            objU = i0Var.U();
            obj = l.f6605a;
            obj2 = objU;
            if (objU == obj) {
                Object objP2 = t.p(null);
                i0Var.t0(objP2);
                obj2 = objP2;
            }
            h1Var = (h1) obj2;
            num = (Integer) h1Var.getValue();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = i2;
            }
            zG = i0Var.g(h1VarW) | i0Var.g(h1VarW2);
            Object objU3 = i0Var.U();
            obj3 = objU3;
            if (zG) {
                Object cVar2 = new in.swiggy.android.rating.compose.common.c(h1Var, h1VarW, h1VarW2);
                i0Var.t0(cVar2);
                obj3 = cVar2;
            } else {
                Object cVar3 = new in.swiggy.android.rating.compose.common.c(h1Var, h1VarW, h1VarW2);
                i0Var.t0(cVar3);
                obj3 = cVar3;
            }
            q qVarA2 = f0.a(qVar2, 5, (PointerInputEventHandler) obj3);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false ? 1 : 0)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA2);
            g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-628333917);
            i9 = 0;
            i10 = 5;
            while (i9 < i10) {
                i9++;
                if (i9 <= iIntValue) {
                    i11 = in.swiggy.android.rating.compose.common.a.rating_star_filled;
                } else {
                    i11 = in.swiggy.android.rating.compose.common.a.rating_star;
                }
                p.a(com.google.android.play.core.appupdate.b.A0(i11, i0Var, i7), null, n2.o(nVar, 24.0f), null, null, b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i7 = i7;
                iIntValue = iIntValue;
                i10 = i10;
                z = true;
                nVar = nVar;
            }
            i0Var.s(i7);
            i0Var.s(true);
            qVar3 = qVar2;
            i8 = i10;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            i8 = i3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.rating.compose.common.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.f(i2, function1, qVar3, i8, (m) obj4, androidx.compose.runtime.j.t(i4 | 1), i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.dlsutils.state.a aVar, m mVar, int i2) {
        aVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1597570884);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        int i4 = 0;
        int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(aVar.n, androidx.compose.runtime.internal.g.d(-521546255, new in.swiggy.android.dlsutils.button.a(aVar, i4), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dlsutils.button.a(aVar, i2, i5);
        }
    }

    public static final boolean h(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 128 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final in.swiggy.android.activityservices.impl.quickOverlayAnimation.f i(DLSLottieAnimationView dLSLottieAnimationView, Function0 function0) {
        dLSLottieAnimationView.getClass();
        in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVar = new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(9, function0);
        dLSLottieAnimationView.c(fVar);
        return fVar;
    }

    public static final void j(DlsTextView dlsTextView, boolean z, float f2) {
        dlsTextView.getClass();
        if (z) {
            dlsTextView.setLetterSpacing((f2 * dlsTextView.getResources().getDisplayMetrics().density) / dlsTextView.getTextSize());
        }
    }

    public static final int k(float f2) {
        return (int) Math.ceil(f2);
    }

    public static androidx.compose.foundation.text.modifiers.b m(androidx.compose.foundation.text.modifiers.b bVar, LayoutDirection layoutDirection, androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar) {
        if (bVar != null && layoutDirection == bVar.f4924a && com.facebook.appevents.c.S(b1Var, layoutDirection).equals(bVar.b) && dVar.l0() == bVar.f4925c.f8723a && hVar == bVar.f4926d) {
            return bVar;
        }
        androidx.compose.foundation.text.modifiers.b bVar2 = androidx.compose.foundation.text.modifiers.b.f4923h;
        if (bVar2 != null && layoutDirection == bVar2.f4924a && com.facebook.appevents.c.S(b1Var, layoutDirection).equals(bVar2.b) && dVar.l0() == bVar2.f4925c.f8723a && hVar == bVar2.f4926d) {
            return bVar2;
        }
        androidx.compose.foundation.text.modifiers.b bVar3 = new androidx.compose.foundation.text.modifiers.b(layoutDirection, com.facebook.appevents.c.S(b1Var, layoutDirection), new androidx.compose.ui.unit.e(dVar.l0(), dVar.s0()), hVar);
        androidx.compose.foundation.text.modifiers.b.f4923h = bVar3;
        return bVar3;
    }

    public static Cipher n(String str) throws JoseException {
        try {
            return Cipher.getInstance(str);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new JoseException(e2.toString(), e2);
        } catch (NoSuchProviderException e3) {
            throw new JoseException(defpackage.w.D("Unable to get a Cipher implementation of ", str, " using provider null"), e3);
        }
    }

    public static final boolean o(IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar) {
        bVar.getClass();
        iFeatureFlags.getClass();
        return Intrinsics.e(iFeatureFlags.getValue("android_im_bottom_bar_kill_switch"), v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) && ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("ImBottomBar", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
    }

    public static final in.swiggy.android.tejas.feature.listing.searchbar.model.a r(String str) {
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(str, in.swiggy.android.tejas.feature.listing.searchbar.model.a.class);
            objA.getClass();
            return (in.swiggy.android.tejas.feature.listing.searchbar.model.a) objA;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(in.swiggy.android.clusterwidget.masthead.b.class.getSimpleName(), e2);
            return new in.swiggy.android.tejas.feature.listing.searchbar.model.a(new in.swiggy.android.tejas.feature.listing.searchbar.model.b(0));
        }
    }

    public static final boolean t(String str) {
        return com.facebook.appevents.j.C(Boolean.valueOf(str == null || str.length() == 0)) && (Intrinsics.e(str, "cart") || Intrinsics.e(str, "payment"));
    }

    public static final void u(b2 b2Var) {
        b2Var.getClass();
        b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("web_cart", null, p0.e(new kotlin.Pair("cartSource", "Accessibility"), new kotlin.Pair("cartEntry", "Accessibility")), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
    }

    public static final String v(String str) {
        String string;
        if (str == null || (string = StringsKt.u0(str).toString()) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    public static final void x(Intent intent, Object obj) {
        intent.getClass();
        in.swiggy.android.deeplink.interfaces.e eVar = obj instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) obj : null;
        String scope = eVar != null ? eVar.getScope() : null;
        if (scope != null) {
            intent.putExtra("extra_inherited_mro_cart_scope", scope);
        }
    }

    public static void y(in.swiggy.android.listingkit.interfaces.c cVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, AnalyticsData analyticsData) {
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData = analyticsData.getExtraData();
        cVar.getClass();
        aVar.getClass();
        analyticsData.getClass();
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        if (extraData != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extraData.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state") || Intrinsics.e(entry.getKey(), "pathway_tab_name")) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
            linkedHashMap.put("journey_type", "DISH_FIRST");
            String str = menuItem.mId;
            str.getClass();
            linkedHashMap.put("item_id", str);
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.listingkit.interfaces.c.O0(cVar, null, aVar.getMenuItem().getRestaurant().a(), extraData, linkedHashMap, 5);
    }

    public static final void z(in.swiggy.android.listingkit.interfaces.c cVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, AnalyticsData analyticsData, String str, String str2) {
        LinkedHashMap linkedHashMap;
        cVar.getClass();
        aVar.getClass();
        analyticsData.getClass();
        str.getClass();
        str2.getClass();
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extraData.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state") || Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_TYPE) || Intrinsics.e(entry.getKey(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
            linkedHashMap.put("journey_type", "DISH_FIRST");
            String str3 = menuItem.mId;
            str3.getClass();
            linkedHashMap.put("item_id", str3);
        } else {
            linkedHashMap = null;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        analyticsData.setAttributionContext("favorites_carousel");
        in.swiggy.android.listingkit.interfaces.c.O0(cVar, defpackage.w.n("t=", str, "~collid=", str2), aVar.getMenuItem().getRestaurant().a(), analyticsData.getExtraData(), linkedHashMap3, 4);
    }

    public boolean l(k1 k1Var) {
        return true;
    }

    public abstract String p();

    public abstract String q();

    public abstract int s();

    public abstract void w(String str);
}
