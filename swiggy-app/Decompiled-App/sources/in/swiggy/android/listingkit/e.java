package in.swiggy.android.listingkit;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.a1;
import androidx.camera.view.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.pager.f0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.core.view.o0;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.swiggy.android.dw.renderer.compose.o;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.header.offers.OffersHeaderViewModel$Companion$showCampaignPage$1;
import in.swiggy.android.feature.header.offers.OffersHeaderViewModel$Companion$showCampaignPage$2;
import in.swiggy.android.listingkit.e;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.splashcommon.view.SwiggySplashImageView;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ContentBoxEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountDownTimerStyleEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.CountdownTimerEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.menu.freebie.compose.kit.MenuFreebieDietaryType;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.scenes.datamodel.TitleRenderPosition;
import in.swiggy.dls.componentkit.scenes.datamodel.g;
import in.swiggy.dls.componentkit.scenes.datamodel.j;
import in.swiggy.dls.componentkit.scenes.datamodel.k;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f55429a;
    public static in.swiggy.android.dls.icon.compose.b b;

    public static in.swiggy.dls.componentkit.scenes.datamodel.f A(MediaInfoOverlayEntity mediaInfoOverlayEntity) {
        in.swiggy.dls.componentkit.scenes.datamodel.c cVar;
        TitleRenderPosition titleRenderPosition;
        List<String> colours;
        GradientStyle gradient;
        GradientStyle gradient2;
        if (mediaInfoOverlayEntity == null || mediaInfoOverlayEntity.getCountdown() == null) {
            cVar = null;
        } else {
            CountdownTimerEntity countdown = mediaInfoOverlayEntity.getCountdown();
            long startTime = countdown != null ? countdown.getStartTime() : 0L;
            CountdownTimerEntity countdown2 = mediaInfoOverlayEntity.getCountdown();
            CountDownTimerStyleEntity countdownBoxStyle = countdown2 != null ? countdown2.getCountdownBoxStyle() : null;
            in.swiggy.dls.componentkit.scenes.datamodel.e eVar = new in.swiggy.dls.componentkit.scenes.datamodel.e(z(countdownBoxStyle != null ? countdownBoxStyle.getDay() : null), z(countdownBoxStyle != null ? countdownBoxStyle.getHour() : null), z(countdownBoxStyle != null ? countdownBoxStyle.getMinute() : null), z(countdownBoxStyle != null ? countdownBoxStyle.getSecond() : null));
            CountdownTimerEntity countdown3 = mediaInfoOverlayEntity.getCountdown();
            float itemSpacing = countdown3 != null ? countdown3.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            CountdownTimerEntity countdown4 = mediaInfoOverlayEntity.getCountdown();
            cVar = new in.swiggy.dls.componentkit.scenes.datamodel.c(startTime, eVar, itemSpacing, y(countdown4 != null ? countdown4.getContainerStyle() : null));
        }
        TitleRenderType titleRenderType = mediaInfoOverlayEntity != null ? mediaInfoOverlayEntity.getTitleRenderType() : null;
        int i2 = titleRenderType == null ? -1 : in.swiggy.android.apputils.scenes.a.f30389a[titleRenderType.ordinal()];
        if (i2 != 1) {
            titleRenderPosition = i2 != 2 ? TitleRenderPosition.INVALID : TitleRenderPosition.BOTTOM;
        } else {
            titleRenderPosition = TitleRenderPosition.OVERLAY;
        }
        TitleRenderPosition titleRenderPosition2 = titleRenderPosition;
        DoTextInfoV2 doTextInfoV2C = g0.c(mediaInfoOverlayEntity != null ? mediaInfoOverlayEntity.getTitle() : null);
        DoTextInfoV2 doTextInfoV2C2 = g0.c(mediaInfoOverlayEntity != null ? mediaInfoOverlayEntity.getSubtitle() : null);
        DoTextInfoV2 doTextInfoV2C3 = g0.c(mediaInfoOverlayEntity != null ? mediaInfoOverlayEntity.getDescription() : null);
        if (mediaInfoOverlayEntity == null || (gradient2 = mediaInfoOverlayEntity.getGradient()) == null || (colours = gradient2.getColours()) == null) {
            colours = EmptyList.f87280a;
        }
        return new in.swiggy.dls.componentkit.scenes.datamodel.f(doTextInfoV2C, doTextInfoV2C2, doTextInfoV2C3, cVar, new g(colours, (mediaInfoOverlayEntity == null || (gradient = mediaInfoOverlayEntity.getGradient()) == null) ? 0 : gradient.getAngle()), titleRenderPosition2);
    }

    public static ArrayList B(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = aVar.B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        for (ComboItemInCart comboItemInCart : aVar.I()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = comboItemInCart.getComboItems().iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MenuItemInCart) it2.next()).m().mId);
            }
            String strC = m.t().c(arrayList2);
            strC.getClass();
            arrayList.add(strC);
        }
        return arrayList;
    }

    public static in.swiggy.android.commonsui.analytics.g C(String str, boolean z) {
        String name;
        int i2;
        int i3;
        in.swiggy.android.commonsui.analytics.g gVar = null;
        if (!z) {
            return null;
        }
        if (str != null) {
            try {
                if (!StringsKt.T(str)) {
                    r rVar = t.f32023a;
                    rVar.getClass();
                    gVar = (in.swiggy.android.commonsui.analytics.g) rVar.b(str, in.swiggy.android.commonsui.analytics.g.Companion.serializer());
                }
            } catch (Exception e2) {
                if (e.class.isAnonymousClass()) {
                    name = e.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = e.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, e2);
                return new in.swiggy.android.commonsui.analytics.g();
            }
        }
        return (gVar == null || 1 > (i2 = gVar.f32114a) || i2 >= 101 || 1 > (i3 = gVar.b) || i3 >= 101) ? new in.swiggy.android.commonsui.analytics.g() : gVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    public static k F(WidgetBorderStyle widgetBorderStyle) {
        boolean z;
        boolean z2;
        boolean z3;
        if (widgetBorderStyle != null) {
            WidgetBorder top = widgetBorderStyle.getTop();
            WidgetBorder right = widgetBorderStyle.getRight();
            WidgetBorder bottom = widgetBorderStyle.getBottom();
            WidgetBorder left = widgetBorderStyle.getLeft();
            String color = top != null ? top.getColor() : null;
            boolean z4 = false;
            float height = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (color == null || StringsKt.T(color)) {
                if ((top != null ? Float.valueOf(top.getHeight()) : null) == null || top.getHeight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            String color2 = right != null ? right.getColor() : null;
            if (color2 == null || StringsKt.T(color2)) {
                if ((right != null ? Float.valueOf(right.getHeight()) : null) == null || right.getHeight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            String color3 = bottom != null ? bottom.getColor() : null;
            if (color3 == null || StringsKt.T(color3)) {
                if ((bottom != null ? Float.valueOf(bottom.getHeight()) : null) == null || bottom.getHeight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            String color4 = left != null ? left.getColor() : null;
            if (color4 == null || StringsKt.T(color4)) {
                if ((left != null ? Float.valueOf(left.getHeight()) : null) == null || left.getHeight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z4 = true;
                }
            }
            if (!z || !z2 || !z3 || !z4) {
                j jVar = new j(top != null ? top.getColor() : null, top != null ? top.getHeight() : 0.0f);
                j jVar2 = new j(right != null ? right.getColor() : null, right != null ? right.getHeight() : 0.0f);
                j jVar3 = new j(bottom != null ? bottom.getColor() : null, bottom != null ? bottom.getHeight() : 0.0f);
                String color5 = left != null ? left.getColor() : null;
                if (left != null) {
                    height = left.getHeight();
                }
                return new k(jVar, jVar3, new j(color5, height), jVar2);
            }
        }
        return null;
    }

    public static final void G(View view, boolean z, float f2, Function0 function0) {
        view.getClass();
        function0.getClass();
        if (z && view.getVisibility() == 0) {
            view.postOnAnimationDelayed(new in.swiggy.android.imPdp.views.g(29, view, function0), (long) (1200.0f * f2));
        }
    }

    public static final boolean H(f0 f0Var, float f2) {
        f0Var.m().getClass();
        return !(((f0Var.s() ? -f2 : w(f0Var)) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : ((f0Var.s() ? -f2 : w(f0Var)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : -1)) > 0);
    }

    public static boolean I(View view) {
        return view.isAttachedToWindow() && view.isLaidOut() && !view.isLayoutRequested() && view.getWidth() > 0 && view.getHeight() > 0 && view.isShown() && view.getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && view.getGlobalVisibleRect(new Rect());
    }

    public static void J(in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.apputils.e eVar, AppCompatActivity appCompatActivity, String str) {
        ArrayList arrayList;
        bVar.getClass();
        sharedPreferences.getClass();
        eVar.getClass();
        appCompatActivity.getClass();
        String string = sharedPreferences.getString("current_city_id", "");
        try {
            arrayList = (ArrayList) m.t().b(sharedPreferences.getString("gamification_city_configuration", "[{\"city_id\":1,\"city_name\":\"BANGALORE\"}]"), new OffersHeaderViewModel$Companion$showCampaignPage$1().getType());
        } catch (JsonSyntaxException unused) {
            arrayList = (ArrayList) m.t().b("[{\"city_id\":1,\"city_name\":\"BANGALORE\"}]", new OffersHeaderViewModel$Companion$showCampaignPage$2().getType());
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(String.valueOf(((in.swiggy.android.tejas.feature.locationbased.cityinfo.a) it.next()).getCityId()), string)) {
                    return;
                }
            }
        }
        h hVar = (h) bVar;
        String strB = hVar.b("offer_page_deeplink", "swiggy://offers");
        if (strB.equalsIgnoreCase("swiggy://offers") || strB.equalsIgnoreCase("swiggy://offers-coupons")) {
            return;
        }
        eVar.a(appCompatActivity, hVar.b("offer_page_deeplink", "swiggy://offers"));
    }

    public static final s K(in.swiggy.android.dovoucher.di.a aVar) {
        if (aVar instanceof in.swiggy.address.searchLocation.service.deleteAddress.state.a) {
            return new in.swiggy.address.searchLocation.ui.dialog.d(((in.swiggy.address.searchLocation.service.deleteAddress.state.a) aVar).f28504c);
        }
        if (aVar instanceof in.swiggy.address.searchLocation.service.deleteAddress.state.b) {
            return new in.swiggy.address.searchLocation.ui.dialog.e(((in.swiggy.address.searchLocation.service.deleteAddress.state.b) aVar).f28505c);
        }
        p.j();
        return null;
    }

    public static void L(View view, CornerRadius cornerRadius, int i2) {
        view.getClass();
        float f2 = view.getResources().getDisplayMetrics().density;
        Float f3 = cornerRadius.f79598a;
        Float f4 = cornerRadius.f79599c;
        Float f5 = cornerRadius.f79600d;
        Float f6 = cornerRadius.b;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = (f3 != null ? f3.floatValue() : 0.0f) * f2;
        float fFloatValue3 = (f3 != null ? f3.floatValue() : 0.0f) * f2;
        float fFloatValue4 = (f6 != null ? f6.floatValue() : 0.0f) * f2;
        float fFloatValue5 = (f6 != null ? f6.floatValue() : 0.0f) * f2;
        float fFloatValue6 = (f5 != null ? f5.floatValue() : 0.0f) * f2;
        float fFloatValue7 = (f5 != null ? f5.floatValue() : 0.0f) * f2;
        float fFloatValue8 = (f4 != null ? f4.floatValue() : 0.0f) * f2;
        if (f4 != null) {
            fFloatValue = f4.floatValue();
        }
        float[] fArr = {fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue * f2};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(i2);
        view.setBackground(gradientDrawable);
        view.setClipToOutline(true);
    }

    public static final void M(SwiggySplashImageView swiggySplashImageView, boolean z, float f2, in.swiggy.android.splashcommon.models.a aVar, Function0 function0) {
        swiggySplashImageView.getClass();
        aVar.getClass();
        function0.getClass();
        if (z && swiggySplashImageView.getVisibility() == 0) {
            swiggySplashImageView.setDrawable(swiggySplashImageView.getContext().getDrawable(aVar.f64518c));
            swiggySplashImageView.setAlpha(1.0f);
            swiggySplashImageView.animate().setUpdateListener(new l(swiggySplashImageView, 22)).scaleX(0.15f).scaleY(0.15f).setDuration((long) (500.0f * f2)).setListener(new in.swiggy.android.mvvm.home.services.h(2, swiggySplashImageView, function0)).start();
        }
    }

    public static final void N(View view, boolean z, float f2, Function0 function0) {
        view.getClass();
        function0.getClass();
        if (!z || view.getVisibility() == 0) {
            return;
        }
        view.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.animate().setStartDelay((long) (300.0f * f2)).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration((long) (500.0f * f2)).setListener(new in.swiggy.android.mvvm.home.services.h(view, function0)).start();
    }

    public static final long O(String str) {
        str.getClass();
        String strX = StringsKt.X(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        int length = strX.length();
        if (length == 6) {
            return i0.c(Long.parseLong(strX, CharsKt.checkRadix(16)) | 4278190080L);
        }
        if (length == 8) {
            return i0.c(Long.parseLong(strX, CharsKt.checkRadix(16)));
        }
        com.google.gson.internal.c.t("Invalid hex color: ".concat(str));
        return 0L;
    }

    public static final a0 P(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            failure = new a0(O(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (a0) failure;
    }

    public static String Q(long j2) {
        return "PointerId(value=" + j2 + ')';
    }

    public static final void R(View view, boolean z, float f2, float f3, float f4) {
        view.getClass();
        if (z && view.getVisibility() != 0) {
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.animate().setStartDelay((long) (100.0f * f4)).alpha(1.0f).translationY(f2).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration((long) (500.0f * f4)).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 3)).start();
        } else {
            if (z || view.getVisibility() != 0) {
                return;
            }
            view.animate().setStartDelay((long) (100.0f * f4)).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(f3).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration((long) (500.0f * f4)).setListener(new in.swiggy.android.nux.bindingadapter.b(view, 4)).start();
        }
    }

    public static final void S(TrackOrderActivity trackOrderActivity, String str, in.swiggy.android.permission.d dVar) {
        TrackOrderActivity trackOrderActivity2 = trackOrderActivity != null ? trackOrderActivity : null;
        if (trackOrderActivity2 != null) {
            dVar.h();
            MutableLiveData mutableLiveData = dVar.f62156f;
            mutableLiveData.removeObservers(trackOrderActivity2);
            dVar.f62154d.invoke();
            mutableLiveData.observe(trackOrderActivity2, new in.swiggy.android.imOverlay.ui.c(16, new in.swiggy.android.orderdetails.viewmodel.account.c(str, trackOrderActivity, 27)));
        }
    }

    public static final void a(i iVar, com.swiggy.android.dw.schema.model.v2.w wVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        iVar.getClass();
        qVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-383227021);
        int i3 = (i0Var.i(iVar) ? 4 : 2) | i2 | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else if (iVar.f26044d.f26057h) {
            i0Var.j0(-692927282);
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            List list = (List) i0Var.k(o.b);
            int i4 = (i3 >> 3) & 112;
            int i5 = i3 << 6;
            q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, iVar, i0Var, (i5 & 7168) | i4 | (i5 & 896));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(2006741779);
            int i6 = 0;
            for (Object obj : iVar.f26045e) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                com.swiggy.android.dw.schema.model.v2.c cVar = (com.swiggy.android.dw.schema.model.v2.c) obj;
                com.swiggy.android.dw.schema.model.v2.f fVar = cVar.f26010c;
                fVar.getClass();
                com.swiggy.android.dw.renderer.compose.f.a(cVar.b, cVar.f26010c, androidx.compose.foundation.layout.w.f3660a.a(n.b, in.swiggy.android.menupage.fragment.g.o(fVar.b)), CollectionsKt.k0(Integer.valueOf(i6), list), i0Var, 0, 0);
                i6 = i7;
            }
            a1.x(i0Var, false, true, false);
        } else {
            i0Var.j0(-693754641);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 5, qVar, iVar, wVar);
        }
    }

    public static final void b(final MenuFreebieDietaryType menuFreebieDietaryType, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1171739651);
        final int i5 = 2;
        int i6 = (i0Var.e(menuFreebieDietaryType.ordinal()) ? 4 : 2) | i2;
        final int i7 = 0;
        final int i8 = 1;
        if (i0Var.Z(i6 & 1, (i6 & 3) != 2)) {
            int[] iArr = in.swiggy.android.widget.menu.freebie.compose.b.f75309a;
            int i9 = iArr[menuFreebieDietaryType.ordinal()];
            if (i9 != 1) {
                if (i9 == 2) {
                    i3 = in.swiggy.android.widget.menu.freebie.compose.c.menu_freebie_item_is_not_veg_content_description;
                } else {
                    if (i9 != 3) {
                        p.j();
                        return;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        function2 = new Function2(menuFreebieDietaryType, i2, i7) { // from class: in.swiggy.android.widget.menu.freebie.compose.a

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f75308a;
                            public final /* synthetic */ MenuFreebieDietaryType b;

                            {
                                this.f75308a = i7;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i10 = this.f75308a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i10) {
                                    case 0:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                y1VarW.f6839d = function2;
            }
            i3 = in.swiggy.android.widget.menu.freebie.compose.c.menu_freebie_item_is_veg_content_description;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, i3);
            int i10 = iArr[menuFreebieDietaryType.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    i4 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
                } else {
                    if (i10 != 3) {
                        p.j();
                        return;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        function2 = new Function2(menuFreebieDietaryType, i2, i8) { // from class: in.swiggy.android.widget.menu.freebie.compose.a

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f75308a;
                            public final /* synthetic */ MenuFreebieDietaryType b;

                            {
                                this.f75308a = i8;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i11 = this.f75308a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i11) {
                                    case 0:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                y1VarW.f6839d = function2;
            }
            i4 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), strA, n2.o(n.b, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 392, 120);
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(menuFreebieDietaryType, i2, i5) { // from class: in.swiggy.android.widget.menu.freebie.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75308a;
                public final /* synthetic */ MenuFreebieDietaryType b;

                {
                    this.f75308a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i11 = this.f75308a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i11) {
                        case 0:
                            e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            e.b(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void c(in.swiggy.android.widget.menu.freebie.compose.kit.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.menu.freebie.compose.kit.a aVar2;
        float f2;
        int i4;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1118370923);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            String str = aVar.f75328e;
            String str2 = aVar.b;
            boolean z2 = str == null || StringsKt.T(str);
            boolean zH = i0Var.h(!z2) | i0Var.g(str2);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var) {
                objU = androidx.compose.runtime.j.p(1);
                i0Var.t0(objU);
            }
            g1 g1Var = (g1) objU;
            boolean z3 = ((s2) g1Var).i() > 1;
            if (z3) {
                f2 = 86.0f;
            } else {
                f2 = !z2 ? 68.0f : 64.0f;
            }
            q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.e(qVar, 1.0f), f2), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), i0.b), 1.0f, in.swiggy.android.dls.compose.theme.a.r0, fVarB), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            n nVar = n.b;
            q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? 2.0f : 0.0f, 1, j2.a(nVar, 1.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            b(aVar.f75329f, i0Var, 0);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            q qVarA2 = j2.a(nVar, 1.0f);
            boolean zG = i0Var.g(g1Var);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                i4 = 2;
                objU2 = new in.swiggy.android.compose.mrocart.r(g1Var, i4);
                i0Var.t0(objU2);
            } else {
                i4 = 2;
            }
            x.g(str2, textStyleV2, textColor, qVarA2, 2, null, 2, false, (Function1) objU2, false, null, null, null, i0Var, 1597872, 0, 7840);
            x0.u(i0Var, true, nVar, 3.0f, i0Var);
            q qVarH2 = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? -5.5f : -3.5f, 1, nVar);
            i2 i2VarA3 = g2.a(fVar2, androidx.compose.ui.b.f6889l, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarH2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            aVar2 = aVar;
            x.g(aVar2.f75326c, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 25008, 384, 4072);
            n1.a(i0Var, n2.s(nVar, 3.5f));
            x.g(aVar2.f75327d, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            String str3 = aVar2.f75328e;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                i0Var.j0(-1241553173);
                z = false;
            } else {
                z = false;
                x0.t(i0Var, -1241553172, nVar, 8.0f, i0Var);
                coil.compose.l.a(str3, null, androidx.compose.ui.draw.n.a(n2.o(nVar, 52.0f), androidx.compose.foundation.shape.g.b(10.0f)), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            aVar2 = aVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(aVar2, qVar, i2, 2);
        }
    }

    public static final void d(in.swiggy.android.widget.menu.freebie.compose.kit.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(91417338);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = aVar.f75325a;
            com.airbnb.lottie.j jVarC = null;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(404801293);
            } else {
                i0Var.j0(404801294);
                jVarC = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62).getValue();
            }
            i0Var.s(false);
            com.airbnb.lottie.j jVar = jVarC;
            n nVar = n.b;
            q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.m(7.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 218.0f), 56.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (jVar != null) {
                i0Var.j0(2063799293);
                com.airbnb.lottie.compose.c.b(jVar, n2.g(n2.s(nVar, 218.0f), 40.0f), false, null, 1, false, androidx.compose.ui.layout.o.b, false, i0Var, 1572912, 1572864, 4128700);
            } else {
                i0Var.j0(2059105986);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(aVar, i2, 23);
        }
    }

    public static final void e(in.swiggy.android.widget.menu.freebie.compose.kit.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1620551836);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarB = androidx.compose.ui.draw.h.b(androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 16.0f, 20.0f, 16.0f, 16.0f), new in.swiggy.android.widget.meals.compose.factory.f(7));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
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
            int i4 = i3 & 14;
            d(aVar, i0Var, i4);
            c(aVar, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2), i0Var, i4 | 48);
            i0Var.s(true);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(aVar, qVar, i2, 19);
        }
    }

    public static final void f(in.swiggy.android.nux.loginsignup.ui.username.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        fVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2092388786);
        int i3 = 4;
        int i4 = (i0Var.i(fVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            in.swiggy.android.commons.utils.a aVar = fVar.f60980k;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 28), androidx.compose.runtime.internal.g.d(53372455, new in.swiggy.android.nux.loginsignup.ui.username.a(fVar), i0Var), i0Var, 48);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(fVar, qVar, i2, i3);
        }
    }

    public static final void g(List list, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(15479645);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zI = ((i3 & 112) == 32) | i0Var.i(list);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.a(list, function1, i4);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.lazy.s.c(null, null, null, null, null, null, false, null, (Function1) objU, i0Var, 0, 511);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.shoppingList.ui.f(list, function1, i2, i5);
        }
    }

    public static final void h(LinearLayout linearLayout, String str, Map map, int i2, in.swiggy.android.commonsui.view.decorations.d dVar) {
        Integer num;
        linearLayout.getClass();
        linearLayout.removeAllViews();
        if (str == null || map == null || i2 <= 0 || (num = (Integer) map.get(str)) == null) {
            return;
        }
        int iIntValue = num.intValue();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(linearLayout.getContext());
        for (int i3 = 0; i3 < i2; i3++) {
            linearLayout.addView(layoutInflaterFrom.inflate(iIntValue, (ViewGroup) linearLayout, false));
        }
        l(linearLayout, dVar);
    }

    public static GradientDrawable.Orientation i(int i2) {
        int i3 = ((i2 % 360) + 360) % 360;
        if (i3 == 0) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        if (i3 == 45) {
            return GradientDrawable.Orientation.BL_TR;
        }
        if (i3 == 90) {
            return GradientDrawable.Orientation.BOTTOM_TOP;
        }
        if (i3 == 135) {
            return GradientDrawable.Orientation.BR_TL;
        }
        if (i3 == 180) {
            return GradientDrawable.Orientation.RIGHT_LEFT;
        }
        if (i3 == 225) {
            return GradientDrawable.Orientation.TR_BL;
        }
        if (i3 != 270) {
            return i3 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        }
        return GradientDrawable.Orientation.TOP_BOTTOM;
    }

    public static void j(View view, CornerRadius cornerRadius, int[] iArr) {
        view.getClass();
        float f2 = view.getResources().getDisplayMetrics().density;
        Float f3 = cornerRadius.f79598a;
        Float f4 = cornerRadius.f79599c;
        Float f5 = cornerRadius.f79600d;
        Float f6 = cornerRadius.b;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
        float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
        float fFloatValue4 = f6 != null ? f6.floatValue() : 0.0f;
        float fFloatValue5 = f6 != null ? f6.floatValue() : 0.0f;
        float fFloatValue6 = f5 != null ? f5.floatValue() : 0.0f;
        float fFloatValue7 = f5 != null ? f5.floatValue() : 0.0f;
        float fFloatValue8 = f4 != null ? f4.floatValue() : 0.0f;
        if (f4 != null) {
            fFloatValue = f4.floatValue();
        }
        float[] fArr = {fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue};
        ArrayList arrayList = new ArrayList(8);
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList.add(Float.valueOf(fArr[i2] * f2));
        }
        float[] fArrB0 = CollectionsKt.B0(arrayList);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArrB0);
        view.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable}));
    }

    public static void k(View view, CornerRadius cornerRadius, in.swiggy.dls.componentkit.scenes.datamodel.d dVar, GradientDrawable.Orientation orientation, float f2, int[] iArr) {
        orientation.getClass();
        float f3 = view.getResources().getDisplayMetrics().density;
        int i2 = (int) (f2 * f3);
        Float f4 = cornerRadius.f79598a;
        Float f5 = cornerRadius.f79599c;
        Float f6 = cornerRadius.f79600d;
        Float f7 = cornerRadius.b;
        float[] fArr = {f4 != null ? f4.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 != null ? f4.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7 != null ? f7.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7 != null ? f7.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6 != null ? f6.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6 != null ? f6.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5 != null ? f5.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5 != null ? f5.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        ArrayList arrayList = new ArrayList(8);
        int i3 = 0;
        for (int i4 = 8; i3 < i4; i4 = 8) {
            arrayList.add(Float.valueOf(fArr[i3] * f3));
            i3++;
        }
        float[] fArrB0 = CollectionsKt.B0(arrayList);
        float[] fArr2 = {(f4 != null ? f4.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f4 != null ? f4.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f7 != null ? f7.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f7 != null ? f7.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f6 != null ? f6.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f6 != null ? f6.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f5 != null ? f5.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2, (f5 != null ? f5.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) - f2};
        ArrayList arrayList2 = new ArrayList(8);
        for (int i5 = 0; i5 < 8; i5++) {
            arrayList2.add(Float.valueOf(fArr2[i5] * f3));
        }
        float[] fArrB1 = CollectionsKt.B0(arrayList2);
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{dVar.f81959c, dVar.f81958a, dVar.f81960d, dVar.b});
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArrB0);
        view.setClipToOutline(true);
        if (iArr.length == 0) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i6 : iArr) {
            arrayList3.add(Integer.valueOf(i6));
        }
        if (arrayList3.size() == 1) {
            arrayList3.add(arrayList3.get(0));
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt.D0(arrayList3));
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadii(fArrB1);
        view.setClipToOutline(true);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, i2, i2, i2, i2);
        view.setBackground(layerDrawable);
    }

    public static final void l(LinearLayout linearLayout, in.swiggy.android.commonsui.view.decorations.d dVar) {
        if (dVar == null) {
            return;
        }
        boolean z = dVar.f32788a;
        int childCount = linearLayout.getChildCount();
        if (childCount == 0) {
            return;
        }
        int dimensionPixelOffset = linearLayout.getResources().getDimensionPixelOffset(dVar.f32789c.intValue());
        int dimensionPixelOffset2 = linearLayout.getResources().getDimensionPixelOffset(dVar.b.intValue());
        int dimensionPixelOffset3 = linearLayout.getResources().getDimensionPixelOffset(dVar.f32790d.intValue());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                if (childCount == 1) {
                    if (z) {
                        marginLayoutParams.topMargin = dimensionPixelOffset2;
                        marginLayoutParams.bottomMargin = dimensionPixelOffset;
                    } else {
                        marginLayoutParams.setMarginStart(dimensionPixelOffset2);
                        marginLayoutParams.setMarginEnd(dimensionPixelOffset);
                    }
                } else if (i2 == 0) {
                    if (z) {
                        marginLayoutParams.topMargin = dimensionPixelOffset2;
                    } else {
                        marginLayoutParams.setMarginStart(dimensionPixelOffset2);
                    }
                } else if (i2 == childCount - 1) {
                    if (z) {
                        marginLayoutParams.topMargin = dimensionPixelOffset3;
                        marginLayoutParams.bottomMargin = dimensionPixelOffset;
                    } else {
                        marginLayoutParams.setMarginStart(dimensionPixelOffset3);
                        marginLayoutParams.setMarginEnd(dimensionPixelOffset);
                    }
                } else if (z) {
                    marginLayoutParams.topMargin = dimensionPixelOffset3;
                } else {
                    marginLayoutParams.setMarginStart(dimensionPixelOffset3);
                }
                childAt.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static final Drawable m(coil3.j jVar, Resources resources) {
        if (jVar instanceof coil3.e) {
            return ((coil3.e) jVar).f13592a;
        }
        return jVar instanceof coil3.a ? new BitmapDrawable(resources, ((coil3.a) jVar).f13451a) : new androidx.appcompat.widget.b(jVar, 1);
    }

    public static final coil3.j n(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new coil3.a(((BitmapDrawable) drawable).getBitmap()) : new coil3.e(drawable);
    }

    public static final void o(LinearLayout linearLayout, ObservableArrayList observableArrayList, Map map, in.swiggy.android.commonsui.view.decorations.d dVar) {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar;
        linearLayout.getClass();
        try {
            linearLayout.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(linearLayout.getContext());
            if (observableArrayList != null) {
                Iterator<T> it = observableArrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it.next();
                    View view = null;
                    if (map == null || (aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(aVar2.getClass())) == null) {
                        aVar = null;
                    }
                    if ((map != null ? (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(aVar2.getClass()) : null) == null) {
                        w.l("ViewBindingAdapters", new Exception("View Mapper could not find value for key " + kotlin.jvm.internal.q.a(aVar2.getClass())));
                    }
                    androidx.databinding.z zVarD = aVar != null ? androidx.databinding.h.d(layoutInflaterFrom, aVar.b, linearLayout, false, null) : null;
                    if (aVar != null) {
                        int i2 = aVar.f57892a;
                        if (zVarD != null) {
                            zVarD.N(i2, aVar2);
                        }
                    }
                    aVar2.init();
                    if (zVarD != null) {
                        zVarD.j();
                    }
                    if (zVarD != null) {
                        view = zVarD.f10142e;
                    }
                    linearLayout.addView(view);
                }
            }
            l(linearLayout, dVar);
        } catch (Exception unused) {
        }
    }

    public static boolean p(ListView listView) {
        return listView.canScrollList(-1);
    }

    public static final Charset q(io.ktor.client.call.e eVar) {
        io.ktor.http.e eVarL;
        eVar.getClass();
        String str = eVar.getHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
        if (str != null) {
            io.ktor.http.e eVar2 = io.ktor.http.e.f86190e;
            eVarL = in.swiggy.android.feature.home.bookinghud.f.L(str);
        } else {
            eVarL = null;
        }
        if (eVarL != null) {
            return io.ktor.http.f.a(eVarL);
        }
        return null;
    }

    public static void r(View view) {
        if (view == null) {
            return;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        String strF = o0.f(view);
        if (Intrinsics.e(strF, "gift_card_image_transition") || Intrinsics.e(strF, "gift_card_toolbar_transition")) {
            o0.n(view, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                r(viewGroup.getChildAt(i2));
            }
        }
    }

    public static final Long s(io.ktor.client.call.e eVar) {
        eVar.getClass();
        String str = eVar.getHeaders().get(Constants.Network.CONTENT_LENGTH_HEADER);
        if (str != null) {
            return StringsKt.s0(10, str);
        }
        return null;
    }

    public static final io.ktor.http.e t(io.ktor.client.request.c cVar) {
        cVar.getClass();
        String strZ = cVar.f86049c.z(Constants.Network.CONTENT_TYPE_HEADER);
        if (strZ == null) {
            return null;
        }
        io.ktor.http.e eVar = io.ktor.http.e.f86190e;
        return in.swiggy.android.feature.home.bookinghud.f.L(strZ);
    }

    public static void u(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
        jArr2[i2 + 2] = jArr[2];
        jArr2[i2 + 3] = jArr[3];
        jArr2[i2 + 4] = jArr[4];
    }

    public static SafeParcelable v(Intent intent, String str, Parcelable.Creator creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        c0.i(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
        parcelObtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return safeParcelable;
    }

    public static final float w(f0 f0Var) {
        return f0Var.m().f4442e == Orientation.Horizontal ? Float.intBitsToFloat((int) (f0Var.r() >> 32)) : Float.intBitsToFloat((int) (f0Var.r() & 4294967295L));
    }

    public static final boolean x(long j2, long j3) {
        return j2 == j3;
    }

    public static in.swiggy.dls.componentkit.scenes.datamodel.a y(ContainerStyle containerStyle) {
        String containerColor;
        List<String> colours;
        GradientStyle gradientStyle;
        GradientStyle gradientStyle2;
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius containerCornerRadius;
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius containerCornerRadius2;
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius containerCornerRadius3;
        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius containerCornerRadius4;
        Padding containerPadding;
        Padding containerPadding2;
        Padding containerPadding3;
        Padding containerPadding4;
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float top = (containerStyle == null || (containerPadding4 = containerStyle.getContainerPadding()) == null) ? 0.0f : containerPadding4.getTop();
        float bottom = (containerStyle == null || (containerPadding3 = containerStyle.getContainerPadding()) == null) ? 0.0f : containerPadding3.getBottom();
        float left = (containerStyle == null || (containerPadding2 = containerStyle.getContainerPadding()) == null) ? 0.0f : containerPadding2.getLeft();
        if (containerStyle != null && (containerPadding = containerStyle.getContainerPadding()) != null) {
            right = containerPadding.getRight();
        }
        in.swiggy.dls.common_component_kit.model.l lVar = new in.swiggy.dls.common_component_kit.model.l(left, top, right, bottom);
        Float fValueOf = null;
        Float fValueOf2 = (containerStyle == null || (containerCornerRadius4 = containerStyle.getContainerCornerRadius()) == null) ? null : Float.valueOf(containerCornerRadius4.getTopLeft());
        Float fValueOf3 = (containerStyle == null || (containerCornerRadius3 = containerStyle.getContainerCornerRadius()) == null) ? null : Float.valueOf(containerCornerRadius3.getTopRight());
        Float fValueOf4 = (containerStyle == null || (containerCornerRadius2 = containerStyle.getContainerCornerRadius()) == null) ? null : Float.valueOf(containerCornerRadius2.getBottomLeft());
        if (containerStyle != null && (containerCornerRadius = containerStyle.getContainerCornerRadius()) != null) {
            fValueOf = Float.valueOf(containerCornerRadius.getBottomRight());
        }
        CornerRadius cornerRadius = new CornerRadius(fValueOf2, fValueOf3, fValueOf4, fValueOf);
        if (containerStyle == null || (containerColor = containerStyle.getContainerColor()) == null) {
            containerColor = "#000000";
        }
        String str = containerColor;
        in.swiggy.dls.componentkit.scenes.datamodel.i iVar = new in.swiggy.dls.componentkit.scenes.datamodel.i();
        if (containerStyle == null || (gradientStyle2 = containerStyle.getGradientStyle()) == null || (colours = gradientStyle2.getColours()) == null) {
            colours = EmptyList.f87280a;
        }
        return new in.swiggy.dls.componentkit.scenes.datamodel.a(lVar, cornerRadius, str, iVar, new g(colours, (containerStyle == null || (gradientStyle = containerStyle.getGradientStyle()) == null) ? 0 : gradientStyle.getAngle()));
    }

    public static in.swiggy.dls.componentkit.scenes.datamodel.b z(ContentBoxEntity contentBoxEntity) {
        TextInfoV2 tertiaryText;
        TextInfoV2 subtext;
        TextInfoV2 text;
        return new in.swiggy.dls.componentkit.scenes.datamodel.b((contentBoxEntity == null || (text = contentBoxEntity.getText()) == null) ? null : g0.c(text), (contentBoxEntity == null || (subtext = contentBoxEntity.getSubtext()) == null) ? null : g0.c(subtext), (contentBoxEntity == null || (tertiaryText = contentBoxEntity.getTertiaryText()) == null) ? null : g0.c(tertiaryText), y(contentBoxEntity != null ? contentBoxEntity.getContainerStyle() : null), F(contentBoxEntity != null ? contentBoxEntity.getBorderStyle() : null));
    }

    public abstract BottomBarItemThemeConfig D();

    public abstract ThemeType E();
}
