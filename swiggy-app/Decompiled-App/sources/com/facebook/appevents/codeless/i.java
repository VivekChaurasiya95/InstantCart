package com.facebook.appevents.codeless;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r0;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.facebook.appevents.codeless.i;
import com.fingerprintjs.android.fingerprint.tools.threading.safe.ExecutionTimeoutException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.OrderStatus;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.contextualtriggerkit.models.TriggerReason;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dodigitalmenu.viewmodel.i0;
import in.swiggy.android.fragments.GenericLoadingFragment;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.do_component_kit.floatingProgressWidget.model.SecondaryButtonStyle;
import in.swiggy.grouporder.states.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.format.parser.ParseException;
import kotlinx.datetime.internal.format.parser.m;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15996a;

    public static final boolean A(ContextualTrigger contextualTrigger) {
        contextualTrigger.getClass();
        return contextualTrigger.getFillColor().length() == 0;
    }

    public static kotlinx.datetime.internal.format.parser.b C(m mVar, String str, kotlinx.datetime.internal.format.parser.b bVar) throws ParseException {
        String string;
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        ArrayList arrayListL = a0.l(new kotlinx.datetime.internal.format.parser.h(bVar, mVar, 0));
        while (true) {
            kotlinx.datetime.internal.format.parser.h hVar = (kotlinx.datetime.internal.format.parser.h) f0.D(arrayListL);
            if (hVar != null) {
                kotlinx.datetime.internal.format.parser.b bVar2 = (kotlinx.datetime.internal.format.parser.b) ((kotlinx.datetime.internal.format.parser.b) hVar.f88381a).copy();
                int iIntValue = hVar.f88382c;
                m mVar2 = hVar.b;
                List list = mVar2.f88385a;
                List list2 = mVar2.b;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        if (!list2.isEmpty()) {
                            int size2 = list2.size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i4 = size2 - 1;
                                arrayListL.add(new kotlinx.datetime.internal.format.parser.h(bVar2, (m) list2.get(size2), iIntValue));
                                if (i4 < 0) {
                                    break;
                                }
                                size2 = i4;
                            }
                        } else {
                            if (iIntValue != str.length()) {
                                arrayList.add(new kotlinx.datetime.internal.format.parser.g(iIntValue, kotlinx.datetime.internal.format.parser.j.f88383a));
                                break;
                            }
                            return bVar2;
                        }
                    } else {
                        Object objA = ((kotlinx.datetime.internal.format.parser.l) mVar2.f88385a.get(i3)).a(bVar2, str, iIntValue);
                        if (!(objA instanceof Integer)) {
                            if (objA instanceof kotlinx.datetime.internal.format.parser.g) {
                                arrayList.add((kotlinx.datetime.internal.format.parser.g) objA);
                                break;
                            }
                            com.google.gson.internal.c.j(objA, "Unexpected parse result: ");
                            return null;
                        }
                        iIntValue = ((Number) objA).intValue();
                        i3++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    e0.t(arrayList, new kotlinx.datetime.internal.format.parser.i());
                }
                if (arrayList.size() == 1) {
                    string = "Position " + ((kotlinx.datetime.internal.format.parser.g) arrayList.get(0)).f88380a + ComposeSessionReplayConstants.Formats.COLON_SPACE + ((String) ((kotlinx.datetime.internal.format.parser.g) arrayList.get(0)).b.invoke());
                } else {
                    StringBuilder sb = new StringBuilder(arrayList.size() * 33);
                    CollectionsKt.Z(arrayList, sb, ", ", new kotlinx.datetime.internal.format.parser.k(i2), 56);
                    string = sb.toString();
                }
                throw new ParseException(string);
            }
        }
    }

    public static final int D(Resources.Theme theme, int i2) {
        theme.getClass();
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i2});
        typedArrayObtainStyledAttributes.getClass();
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static void E(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final Object G(long j2, Function0 function0) {
        Object failure;
        Object failure2;
        StackTraceElement[] stackTrace;
        function0.getClass();
        List listV = null;
        AtomicReference atomicReference = new AtomicReference(null);
        Boolean bool = (Boolean) com.fingerprintjs.android.fingerprint.tools.threading.safe.a.f16467a.get();
        if (bool == null ? false : bool.booleanValue()) {
            LogInstrumentation.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", new IllegalStateException());
        }
        try {
            kotlin.k kVar = Result.b;
            failure = com.fingerprintjs.android.fingerprint.tools.threading.a.f16465a.submit(new com.airbnb.lottie.e(3, atomicReference, function0));
            failure.getClass();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            return new Result.Failure(thA);
        }
        Future future = (Future) failure;
        try {
            failure2 = future.get(j2, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            kotlin.k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        Throwable thA2 = Result.a(failure2);
        if (thA2 != null) {
            try {
                if (!(thA2 instanceof TimeoutException)) {
                    throw thA2;
                }
                TimeoutException timeoutException = (TimeoutException) thA2;
                Thread thread = (Thread) atomicReference.get();
                if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
                    listV = x.v(stackTrace);
                }
                throw new ExecutionTimeoutException(timeoutException, listV);
            } catch (Throwable th3) {
                kotlin.k kVar4 = Result.b;
                failure2 = new Result.Failure(th3);
            }
        }
        if (Result.a(failure2) != null) {
            try {
                future.cancel(true);
            } catch (Throwable th4) {
                kotlin.k kVar5 = Result.b;
                new Result.Failure(th4);
            }
        }
        return failure2;
    }

    public static q H(q qVar) {
        qVar.getClass();
        return qVar.then(new in.swiggy.android.screenshotcapture.kit.a0());
    }

    public static final in.swiggy.android.contextualtriggerkit.models.a I(ContextualTrigger contextualTrigger, in.swiggy.android.commonapp.navigator.d dVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        String mediaUrl;
        String link;
        TriggerReason triggerReason;
        dVar.getClass();
        cVar.getClass();
        String collapsedTitle = contextualTrigger.getCollapsedTitle();
        String title = contextualTrigger.getTitle();
        String subtitle = contextualTrigger.getSubtitle();
        TextColor textColorJ = J(contextualTrigger.getSubtitleColor());
        TextColor textColorJ2 = J(contextualTrigger.getTitleColor());
        TextColor textColorJ3 = J(contextualTrigger.getCollapsedTitleColor());
        String strokeColor = contextualTrigger.getStrokeColor();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        p pVarD = in.swiggy.android.dlsutils.e.d(strokeColor, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
        String crossTintColor = contextualTrigger.getCrossTintColor();
        if (contextualTrigger.isLottie()) {
            mediaUrl = contextualTrigger.getMediaUrl();
        } else {
            String mediaUrl2 = contextualTrigger.getMediaUrl();
            if (!A(contextualTrigger)) {
                f2 = 31.0f;
            }
            mediaUrl = in.swiggy.android.commonapp.navigator.d.o(mediaUrl2, f2, A(contextualTrigger) ? 54.0f : 28.0f, cVar);
        }
        String str = mediaUrl;
        boolean zIsLottie = contextualTrigger.isLottie();
        CTA cta = contextualTrigger.getCta();
        String strM = "";
        if (cta == null || (link = cta.getLink()) == null) {
            link = "";
        }
        String id = contextualTrigger.getId();
        String requestId = contextualTrigger.getRequestId();
        long showAfterTime = ((long) contextualTrigger.getShowAfterTime()) * 1000;
        String str2 = link;
        long hideAfterTime = 1000 * ((long) contextualTrigger.getHideAfterTime());
        String subtitleColor = contextualTrigger.getSubtitleColor();
        AccessibilityData accessibility = contextualTrigger.getAccessibility();
        if (accessibility != null) {
            strM = w.m(accessibility.getAltText(), CLConstants.DOT_SALT_DELIMETER, accessibility.getAltTextCta());
        }
        String str3 = strM;
        CardThemeColor cardThemeColorA = in.swiggy.android.dlsutils.a.a(contextualTrigger.getFillColor(), CardThemeColor.COLOR_BACKGROUND_PRIMARY);
        int i2 = in.swiggy.android.discovery.contextualtrigger.triggers.usecase.d.f41773a[contextualTrigger.getCondition().ordinal()];
        if (i2 == 1) {
            triggerReason = TriggerReason.MenuVisits;
        } else if (i2 != 2) {
            triggerReason = i2 != 3 ? TriggerReason.None : TriggerReason.Search;
        } else {
            triggerReason = TriggerReason.Time;
        }
        return new in.swiggy.android.contextualtriggerkit.models.a(collapsedTitle, title, subtitle, textColorJ, textColorJ2, textColorJ3, pVarD, crossTintColor, str, zIsLottie, str2, id, requestId, showAfterTime, hideAfterTime, subtitleColor, str3, cardThemeColorA, true, null, null, triggerReason, contextualTrigger.getFillColor().length() == 0, contextualTrigger.getHideCrossIcon());
    }

    public static final TextColor J(String str) {
        str.getClass();
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public static in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a K(in.swiggy.android.tejas.feature.floatingprogressbutton.model.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, i0 i0Var, i0 i0Var2) {
        String strK;
        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar2;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a aVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h hVar;
        bVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        String strB = bVar.b();
        if (strB != null) {
            in.swiggy.android.commons.utils.imageutil.g gVar2 = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            strK = in.swiggy.android.commons.utils.imageutil.g.k(businessLine, strB);
        } else {
            strK = null;
        }
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.a aVarE = bVar.e();
        if (aVarE != null) {
            TextInfoV2 textInfoV2B = aVarE.b();
            String title = textInfoV2B != null ? textInfoV2B.getTitle() : null;
            Integer numA = aVarE.a();
            bVar2 = new in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b(title, numA != null ? numA.intValue() : 8, null, SecondaryButtonStyle.TEXT);
        } else {
            bVar2 = null;
        }
        ContainerStyleV2 containerStyleV2C = bVar.c();
        if (containerStyleV2C != null) {
            Padding padding = containerStyleV2C.getPadding();
            in.swiggy.dls.common_component_kit.model.l lVar = padding != null ? new in.swiggy.dls.common_component_kit.model.l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
            WidgetMargin margin = containerStyleV2C.getMargin();
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar = margin != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j(margin.getStart(), margin.getTop(), margin.getEnd(), margin.getBottom()) : null;
            CornerRadius cornerRadius = containerStyleV2C.getCornerRadius();
            in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius2 = cornerRadius != null ? new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(cornerRadius.getTopLeft()), Float.valueOf(cornerRadius.getTopRight()), Float.valueOf(cornerRadius.getBottomLeft()), Float.valueOf(cornerRadius.getBottomRight())) : null;
            BackgroundDetailsV2 background = containerStyleV2C.getBackground();
            if (background != null) {
                String image = background.getImage();
                String color = background.getColor();
                String lottie = background.getLottie();
                String backgroundColor = background.getBackgroundColor();
                in.swiggy.android.tejas.commons.gradient.b linearGradient = background.getLinearGradient();
                aVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a(image, color, lottie, backgroundColor, linearGradient != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.i(linearGradient.a(), in.swiggy.android.tejas.commons.gradient.c.a(linearGradient.b())) : null);
            } else {
                aVar = null;
            }
            BorderStyleV2 borderStyle = containerStyleV2C.getBorderStyle();
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b bVar3 = borderStyle != null ? new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b(borderStyle.getColor(), borderStyle.getHeight(), borderStyle.getBlurValue(), borderStyle.getOpacity()) : null;
            FavouriteItemStyle dimension = containerStyleV2C.getDimension();
            if (dimension == null) {
                hVar = null;
            } else {
                in.swiggy.android.listingkit.utils.c cVar2 = new in.swiggy.android.listingkit.utils.c(cVar, dimension.getWidth(), dimension.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                in.swiggy.android.commons.utils.contextservice.b bVar4 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                int iD = bVar4.b.d();
                float fT = bVar4.t();
                int iD2 = cVar2.d();
                int i2 = (iD2 <= 0 || iD <= 0) ? 73 : (int) ((iD2 / iD) * 100.0f);
                int iC = cVar2.c();
                int i3 = (iC <= 0 || fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 60 : (int) (iC / fT);
                hVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h(new in.swiggy.dls.common_component_kit.model.g(i2, i3), new in.swiggy.dls.common_component_kit.model.g(i2, i3), dimension.getAdaptive());
            }
            gVar = new in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g(lVar, jVar, cornerRadius2, aVar, bVar3, hVar, null);
        } else {
            gVar = null;
        }
        float fL = bVar.l();
        String strK2 = bVar.k();
        int iD3 = bVar.d();
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.e eVarJ = bVar.j();
        String strA = eVarJ != null ? eVarJ.a() : null;
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.e eVarJ2 = bVar.j();
        String strB2 = eVarJ2 != null ? eVarJ2.b() : null;
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.e eVarJ3 = bVar.j();
        return new in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a(fL, 0, 100, strK2, null, null, iD3, strK, strA, strB2, eVarJ3 != null ? eVarJ3.c() : 6, bVar2, null, gVar, i0Var, i0Var2, new in.swiggy.android.widget.stackedDiscovery.utils.b(15));
    }

    public static final q L(q qVar, float f2) {
        return qVar.then(new androidx.compose.ui.x(f2));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:104:0x0202  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:91:0x0132  */
    /* JADX WARN: Code duplicated, block: B:93:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0169  */
    /* JADX WARN: Code duplicated, block: B:96:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0178  */
    public static final void a(final String str, q qVar, final b1 b1Var, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        q qVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.text.style.j jVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        final boolean z3;
        final q qVar3;
        final int i16;
        final androidx.compose.ui.text.style.j jVar3;
        final int i17;
        y1 y1VarW;
        int i18;
        androidx.compose.ui.text.style.j jVar4;
        int i19;
        androidx.compose.ui.text.style.j jVar5;
        boolean z4;
        long jC;
        g0 g0Var;
        String str2;
        int i20;
        androidx.compose.runtime.i0 i0Var2;
        b1 b1VarB;
        in.swiggy.android.dls.compose.theme.w wVar;
        int i21;
        str.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(748010814);
        if ((i4 & 6) == 0) {
            i6 = (i0Var3.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i22 = i5 & 2;
        if (i22 == 0) {
            if ((i4 & 48) == 0) {
                qVar2 = qVar;
                i6 |= i0Var3.g(qVar2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if (i0Var3.g(b1Var)) {
                    i21 = 256;
                } else {
                    i21 = 128;
                }
                i6 |= i21;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    i8 = i2;
                    if (i0Var3.e(i8)) {
                        i9 = Barcode.FORMAT_PDF417;
                    } else {
                        i9 = 1024;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 16;
                if (i10 != 0) {
                    if ((i4 & 24576) == 0) {
                        jVar2 = jVar;
                        if (i0Var3.g(jVar2)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 32;
                    if (i12 != 0) {
                        if ((196608 & i4) == 0) {
                            i13 = i3;
                            if (i0Var3.e(i13)) {
                                i14 = 131072;
                            } else {
                                i14 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i6 |= i14;
                        }
                        i15 = i6 | 14155776;
                        if ((4793491 & i15) != 4793490) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var3.Z(i15 & 1, z2)) {
                            i0Var3.e0();
                            if ((i4 & 1) != 0 || i0Var3.F()) {
                                if (i22 != 0) {
                                    qVar2 = n.b;
                                }
                                if (i7 != 0) {
                                    i18 = Integer.MAX_VALUE;
                                } else {
                                    i18 = i8;
                                }
                                if (i10 != 0) {
                                    jVar4 = null;
                                } else {
                                    jVar4 = jVar2;
                                }
                                if (i12 != 0) {
                                    i13 = 1;
                                }
                                i19 = i18;
                                jVar5 = jVar4;
                                z4 = true;
                            } else {
                                i0Var3.c0();
                                z4 = z;
                                i19 = i8;
                                jVar5 = jVar2;
                            }
                            q qVar4 = qVar2;
                            int i23 = i13;
                            i0Var3.t();
                            jC = b1Var.c();
                            i0Var3.j0(1076531830);
                            g0Var = (g0) i0Var3.k(l0.f44793a);
                            i0Var3.s(false);
                            if (b1Var.equals(g0Var.u)) {
                                String upperCase = str.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                str2 = upperCase;
                            } else {
                                str2 = str;
                            }
                            if (z4) {
                                i0Var3.j0(1578870530);
                                b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                                i0Var3.s(false);
                                i0Var2 = i0Var3;
                                i20 = i15;
                            } else {
                                i0Var3.j0(1578871128);
                                if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                                    i0Var3.j0(1578872905);
                                    i0Var3.j0(-843438364);
                                    i0Var3.j0(468356887);
                                    wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                    i0Var3.s(false);
                                    if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                        jC = in.swiggy.android.dls.compose.theme.a.s0;
                                        i0Var3.s(false);
                                    } else {
                                        jC = in.swiggy.android.dls.compose.theme.a.Y;
                                        i0Var3.s(false);
                                    }
                                } else {
                                    i0Var3.j0(1578873443);
                                }
                                i0Var3.s(false);
                                i20 = i15;
                                i0Var2 = i0Var3;
                                b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                                i0Var2.s(false);
                            }
                            androidx.compose.ui.text.style.j jVar6 = jVar5;
                            int i24 = i19;
                            String str3 = str2;
                            androidx.compose.runtime.i0 i0Var4 = i0Var2;
                            in.swiggy.android.commons.utils.c.p(str3, qVar4, 0L, 0L, null, 0L, jVar6, 0L, i23, false, i24, 0, null, b1VarB, false, i0Var4, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                            i0Var = i0Var4;
                            qVar3 = qVar4;
                            jVar3 = jVar6;
                            i17 = i23;
                            i16 = i24;
                            z3 = z4;
                        } else {
                            i0Var = i0Var3;
                            i0Var.c0();
                            z3 = z;
                            qVar3 = qVar2;
                            i16 = i8;
                            jVar3 = jVar2;
                            i17 = i13;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    i13 = i3;
                    i15 = i6 | 14155776;
                    if ((4793491 & i15) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var3.Z(i15 & 1, z2)) {
                        i0Var3.e0();
                        if ((i4 & 1) != 0) {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        } else {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        }
                        q qVar5 = qVar2;
                        int i25 = i13;
                        i0Var3.t();
                        jC = b1Var.c();
                        i0Var3.j0(1076531830);
                        g0Var = (g0) i0Var3.k(l0.f44793a);
                        i0Var3.s(false);
                        if (b1Var.equals(g0Var.u)) {
                            String upperCase2 = str.toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            str2 = upperCase2;
                        } else {
                            str2 = str;
                        }
                        if (z4) {
                            i0Var3.j0(1578870530);
                            b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                            i20 = i15;
                        } else {
                            i0Var3.j0(1578871128);
                            if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                                i0Var3.j0(1578872905);
                                i0Var3.j0(-843438364);
                                i0Var3.j0(468356887);
                                wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                    jC = in.swiggy.android.dls.compose.theme.a.s0;
                                    i0Var3.s(false);
                                } else {
                                    jC = in.swiggy.android.dls.compose.theme.a.Y;
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.j0(1578873443);
                            }
                            i0Var3.s(false);
                            i20 = i15;
                            i0Var2 = i0Var3;
                            b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.text.style.j jVar7 = jVar5;
                        int i26 = i19;
                        String str4 = str2;
                        androidx.compose.runtime.i0 i0Var5 = i0Var2;
                        in.swiggy.android.commons.utils.c.p(str4, qVar5, 0L, 0L, null, 0L, jVar7, 0L, i25, false, i26, 0, null, b1VarB, false, i0Var5, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                        i0Var = i0Var5;
                        qVar3 = qVar5;
                        jVar3 = jVar7;
                        i17 = i25;
                        i16 = i26;
                        z3 = z4;
                    } else {
                        i0Var = i0Var3;
                        i0Var.c0();
                        z3 = z;
                        qVar3 = qVar2;
                        i16 = i8;
                        jVar3 = jVar2;
                        i17 = i13;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                jVar2 = jVar;
                i12 = i5 & 32;
                if (i12 != 0) {
                    if ((196608 & i4) == 0) {
                        i13 = i3;
                        if (i0Var3.e(i13)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 14155776;
                    if ((4793491 & i15) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var3.Z(i15 & 1, z2)) {
                        i0Var3.e0();
                        if ((i4 & 1) != 0) {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        } else {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        }
                        q qVar6 = qVar2;
                        int i27 = i13;
                        i0Var3.t();
                        jC = b1Var.c();
                        i0Var3.j0(1076531830);
                        g0Var = (g0) i0Var3.k(l0.f44793a);
                        i0Var3.s(false);
                        if (b1Var.equals(g0Var.u)) {
                            String upperCase3 = str.toUpperCase(Locale.ROOT);
                            upperCase3.getClass();
                            str2 = upperCase3;
                        } else {
                            str2 = str;
                        }
                        if (z4) {
                            i0Var3.j0(1578870530);
                            b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                            i20 = i15;
                        } else {
                            i0Var3.j0(1578871128);
                            if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                                i0Var3.j0(1578872905);
                                i0Var3.j0(-843438364);
                                i0Var3.j0(468356887);
                                wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                    jC = in.swiggy.android.dls.compose.theme.a.s0;
                                    i0Var3.s(false);
                                } else {
                                    jC = in.swiggy.android.dls.compose.theme.a.Y;
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.j0(1578873443);
                            }
                            i0Var3.s(false);
                            i20 = i15;
                            i0Var2 = i0Var3;
                            b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.text.style.j jVar8 = jVar5;
                        int i28 = i19;
                        String str5 = str2;
                        androidx.compose.runtime.i0 i0Var6 = i0Var2;
                        in.swiggy.android.commons.utils.c.p(str5, qVar6, 0L, 0L, null, 0L, jVar8, 0L, i27, false, i28, 0, null, b1VarB, false, i0Var6, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                        i0Var = i0Var6;
                        qVar3 = qVar6;
                        jVar3 = jVar8;
                        i17 = i27;
                        i16 = i28;
                        z3 = z4;
                    } else {
                        i0Var = i0Var3;
                        i0Var.c0();
                        z3 = z;
                        qVar3 = qVar2;
                        i16 = i8;
                        jVar3 = jVar2;
                        i17 = i13;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i13 = i3;
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar7 = qVar2;
                    int i29 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase4 = str.toUpperCase(Locale.ROOT);
                        upperCase4.getClass();
                        str2 = upperCase4;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar9 = jVar5;
                    int i210 = i19;
                    String str6 = str2;
                    androidx.compose.runtime.i0 i0Var7 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str6, qVar7, 0L, 0L, null, 0L, jVar9, 0L, i29, false, i210, 0, null, b1VarB, false, i0Var7, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var7;
                    qVar3 = qVar7;
                    jVar3 = jVar9;
                    i17 = i29;
                    i16 = i210;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 3072;
            i8 = i2;
            i10 = i5 & 16;
            if (i10 != 0) {
                if ((i4 & 24576) == 0) {
                    jVar2 = jVar;
                    if (i0Var3.g(jVar2)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 32;
                if (i12 != 0) {
                    if ((196608 & i4) == 0) {
                        i13 = i3;
                        if (i0Var3.e(i13)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 14155776;
                    if ((4793491 & i15) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var3.Z(i15 & 1, z2)) {
                        i0Var3.e0();
                        if ((i4 & 1) != 0) {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        } else {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        }
                        q qVar8 = qVar2;
                        int i211 = i13;
                        i0Var3.t();
                        jC = b1Var.c();
                        i0Var3.j0(1076531830);
                        g0Var = (g0) i0Var3.k(l0.f44793a);
                        i0Var3.s(false);
                        if (b1Var.equals(g0Var.u)) {
                            String upperCase5 = str.toUpperCase(Locale.ROOT);
                            upperCase5.getClass();
                            str2 = upperCase5;
                        } else {
                            str2 = str;
                        }
                        if (z4) {
                            i0Var3.j0(1578870530);
                            b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                            i20 = i15;
                        } else {
                            i0Var3.j0(1578871128);
                            if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                                i0Var3.j0(1578872905);
                                i0Var3.j0(-843438364);
                                i0Var3.j0(468356887);
                                wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                    jC = in.swiggy.android.dls.compose.theme.a.s0;
                                    i0Var3.s(false);
                                } else {
                                    jC = in.swiggy.android.dls.compose.theme.a.Y;
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.j0(1578873443);
                            }
                            i0Var3.s(false);
                            i20 = i15;
                            i0Var2 = i0Var3;
                            b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.text.style.j jVar10 = jVar5;
                        int i212 = i19;
                        String str7 = str2;
                        androidx.compose.runtime.i0 i0Var8 = i0Var2;
                        in.swiggy.android.commons.utils.c.p(str7, qVar8, 0L, 0L, null, 0L, jVar10, 0L, i211, false, i212, 0, null, b1VarB, false, i0Var8, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                        i0Var = i0Var8;
                        qVar3 = qVar8;
                        jVar3 = jVar10;
                        i17 = i211;
                        i16 = i212;
                        z3 = z4;
                    } else {
                        i0Var = i0Var3;
                        i0Var.c0();
                        z3 = z;
                        qVar3 = qVar2;
                        i16 = i8;
                        jVar3 = jVar2;
                        i17 = i13;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i13 = i3;
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar9 = qVar2;
                    int i213 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase6 = str.toUpperCase(Locale.ROOT);
                        upperCase6.getClass();
                        str2 = upperCase6;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar11 = jVar5;
                    int i214 = i19;
                    String str8 = str2;
                    androidx.compose.runtime.i0 i0Var9 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str8, qVar9, 0L, 0L, null, 0L, jVar11, 0L, i213, false, i214, 0, null, b1VarB, false, i0Var9, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var9;
                    qVar3 = qVar9;
                    jVar3 = jVar11;
                    i17 = i213;
                    i16 = i214;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 24576;
            jVar2 = jVar;
            i12 = i5 & 32;
            if (i12 != 0) {
                if ((196608 & i4) == 0) {
                    i13 = i3;
                    if (i0Var3.e(i13)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar10 = qVar2;
                    int i215 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase7 = str.toUpperCase(Locale.ROOT);
                        upperCase7.getClass();
                        str2 = upperCase7;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar12 = jVar5;
                    int i216 = i19;
                    String str9 = str2;
                    androidx.compose.runtime.i0 i0Var10 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str9, qVar10, 0L, 0L, null, 0L, jVar12, 0L, i215, false, i216, 0, null, b1VarB, false, i0Var10, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var10;
                    qVar3 = qVar10;
                    jVar3 = jVar12;
                    i17 = i215;
                    i16 = i216;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i13 = i3;
            i15 = i6 | 14155776;
            if ((4793491 & i15) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var3.Z(i15 & 1, z2)) {
                i0Var3.e0();
                if ((i4 & 1) != 0) {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                } else {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                }
                q qVar11 = qVar2;
                int i217 = i13;
                i0Var3.t();
                jC = b1Var.c();
                i0Var3.j0(1076531830);
                g0Var = (g0) i0Var3.k(l0.f44793a);
                i0Var3.s(false);
                if (b1Var.equals(g0Var.u)) {
                    String upperCase8 = str.toUpperCase(Locale.ROOT);
                    upperCase8.getClass();
                    str2 = upperCase8;
                } else {
                    str2 = str;
                }
                if (z4) {
                    i0Var3.j0(1578870530);
                    b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                    i20 = i15;
                } else {
                    i0Var3.j0(1578871128);
                    if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                        i0Var3.j0(1578872905);
                        i0Var3.j0(-843438364);
                        i0Var3.j0(468356887);
                        wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                            jC = in.swiggy.android.dls.compose.theme.a.s0;
                            i0Var3.s(false);
                        } else {
                            jC = in.swiggy.android.dls.compose.theme.a.Y;
                            i0Var3.s(false);
                        }
                    } else {
                        i0Var3.j0(1578873443);
                    }
                    i0Var3.s(false);
                    i20 = i15;
                    i0Var2 = i0Var3;
                    b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    i0Var2.s(false);
                }
                androidx.compose.ui.text.style.j jVar13 = jVar5;
                int i218 = i19;
                String str10 = str2;
                androidx.compose.runtime.i0 i0Var11 = i0Var2;
                in.swiggy.android.commons.utils.c.p(str10, qVar11, 0L, 0L, null, 0L, jVar13, 0L, i217, false, i218, 0, null, b1VarB, false, i0Var11, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                i0Var = i0Var11;
                qVar3 = qVar11;
                jVar3 = jVar13;
                i17 = i217;
                i16 = i218;
                z3 = z4;
            } else {
                i0Var = i0Var3;
                i0Var.c0();
                z3 = z;
                qVar3 = qVar2;
                i16 = i8;
                jVar3 = jVar2;
                i17 = i13;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 48;
        qVar2 = qVar;
        if ((i4 & 384) == 0) {
            if (i0Var3.g(b1Var)) {
                i21 = 256;
            } else {
                i21 = 128;
            }
            i6 |= i21;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                i8 = i2;
                if (i0Var3.e(i8)) {
                    i9 = Barcode.FORMAT_PDF417;
                } else {
                    i9 = 1024;
                }
                i6 |= i9;
            }
            i10 = i5 & 16;
            if (i10 != 0) {
                if ((i4 & 24576) == 0) {
                    jVar2 = jVar;
                    if (i0Var3.g(jVar2)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 32;
                if (i12 != 0) {
                    if ((196608 & i4) == 0) {
                        i13 = i3;
                        if (i0Var3.e(i13)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i6 |= i14;
                    }
                    i15 = i6 | 14155776;
                    if ((4793491 & i15) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var3.Z(i15 & 1, z2)) {
                        i0Var3.e0();
                        if ((i4 & 1) != 0) {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        } else {
                            if (i22 != 0) {
                                qVar2 = n.b;
                            }
                            if (i7 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i8;
                            }
                            if (i10 != 0) {
                                jVar4 = null;
                            } else {
                                jVar4 = jVar2;
                            }
                            if (i12 != 0) {
                                i13 = 1;
                            }
                            i19 = i18;
                            jVar5 = jVar4;
                            z4 = true;
                        }
                        q qVar12 = qVar2;
                        int i219 = i13;
                        i0Var3.t();
                        jC = b1Var.c();
                        i0Var3.j0(1076531830);
                        g0Var = (g0) i0Var3.k(l0.f44793a);
                        i0Var3.s(false);
                        if (b1Var.equals(g0Var.u)) {
                            String upperCase9 = str.toUpperCase(Locale.ROOT);
                            upperCase9.getClass();
                            str2 = upperCase9;
                        } else {
                            str2 = str;
                        }
                        if (z4) {
                            i0Var3.j0(1578870530);
                            b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                            i20 = i15;
                        } else {
                            i0Var3.j0(1578871128);
                            if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                                i0Var3.j0(1578872905);
                                i0Var3.j0(-843438364);
                                i0Var3.j0(468356887);
                                wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                    jC = in.swiggy.android.dls.compose.theme.a.s0;
                                    i0Var3.s(false);
                                } else {
                                    jC = in.swiggy.android.dls.compose.theme.a.Y;
                                    i0Var3.s(false);
                                }
                            } else {
                                i0Var3.j0(1578873443);
                            }
                            i0Var3.s(false);
                            i20 = i15;
                            i0Var2 = i0Var3;
                            b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.text.style.j jVar14 = jVar5;
                        int i2110 = i19;
                        String str11 = str2;
                        androidx.compose.runtime.i0 i0Var12 = i0Var2;
                        in.swiggy.android.commons.utils.c.p(str11, qVar12, 0L, 0L, null, 0L, jVar14, 0L, i219, false, i2110, 0, null, b1VarB, false, i0Var12, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                        i0Var = i0Var12;
                        qVar3 = qVar12;
                        jVar3 = jVar14;
                        i17 = i219;
                        i16 = i2110;
                        z3 = z4;
                    } else {
                        i0Var = i0Var3;
                        i0Var.c0();
                        z3 = z;
                        qVar3 = qVar2;
                        i16 = i8;
                        jVar3 = jVar2;
                        i17 = i13;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i13 = i3;
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar13 = qVar2;
                    int i2111 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase10 = str.toUpperCase(Locale.ROOT);
                        upperCase10.getClass();
                        str2 = upperCase10;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar15 = jVar5;
                    int i2112 = i19;
                    String str12 = str2;
                    androidx.compose.runtime.i0 i0Var13 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str12, qVar13, 0L, 0L, null, 0L, jVar15, 0L, i2111, false, i2112, 0, null, b1VarB, false, i0Var13, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var13;
                    qVar3 = qVar13;
                    jVar3 = jVar15;
                    i17 = i2111;
                    i16 = i2112;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 24576;
            jVar2 = jVar;
            i12 = i5 & 32;
            if (i12 != 0) {
                if ((196608 & i4) == 0) {
                    i13 = i3;
                    if (i0Var3.e(i13)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar14 = qVar2;
                    int i2113 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase11 = str.toUpperCase(Locale.ROOT);
                        upperCase11.getClass();
                        str2 = upperCase11;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar16 = jVar5;
                    int i2114 = i19;
                    String str13 = str2;
                    androidx.compose.runtime.i0 i0Var14 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str13, qVar14, 0L, 0L, null, 0L, jVar16, 0L, i2113, false, i2114, 0, null, b1VarB, false, i0Var14, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var14;
                    qVar3 = qVar14;
                    jVar3 = jVar16;
                    i17 = i2113;
                    i16 = i2114;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i13 = i3;
            i15 = i6 | 14155776;
            if ((4793491 & i15) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var3.Z(i15 & 1, z2)) {
                i0Var3.e0();
                if ((i4 & 1) != 0) {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                } else {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                }
                q qVar15 = qVar2;
                int i2115 = i13;
                i0Var3.t();
                jC = b1Var.c();
                i0Var3.j0(1076531830);
                g0Var = (g0) i0Var3.k(l0.f44793a);
                i0Var3.s(false);
                if (b1Var.equals(g0Var.u)) {
                    String upperCase12 = str.toUpperCase(Locale.ROOT);
                    upperCase12.getClass();
                    str2 = upperCase12;
                } else {
                    str2 = str;
                }
                if (z4) {
                    i0Var3.j0(1578870530);
                    b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                    i20 = i15;
                } else {
                    i0Var3.j0(1578871128);
                    if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                        i0Var3.j0(1578872905);
                        i0Var3.j0(-843438364);
                        i0Var3.j0(468356887);
                        wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                            jC = in.swiggy.android.dls.compose.theme.a.s0;
                            i0Var3.s(false);
                        } else {
                            jC = in.swiggy.android.dls.compose.theme.a.Y;
                            i0Var3.s(false);
                        }
                    } else {
                        i0Var3.j0(1578873443);
                    }
                    i0Var3.s(false);
                    i20 = i15;
                    i0Var2 = i0Var3;
                    b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    i0Var2.s(false);
                }
                androidx.compose.ui.text.style.j jVar17 = jVar5;
                int i2116 = i19;
                String str14 = str2;
                androidx.compose.runtime.i0 i0Var15 = i0Var2;
                in.swiggy.android.commons.utils.c.p(str14, qVar15, 0L, 0L, null, 0L, jVar17, 0L, i2115, false, i2116, 0, null, b1VarB, false, i0Var15, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                i0Var = i0Var15;
                qVar3 = qVar15;
                jVar3 = jVar17;
                i17 = i2115;
                i16 = i2116;
                z3 = z4;
            } else {
                i0Var = i0Var3;
                i0Var.c0();
                z3 = z;
                qVar3 = qVar2;
                i16 = i8;
                jVar3 = jVar2;
                i17 = i13;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 3072;
        i8 = i2;
        i10 = i5 & 16;
        if (i10 != 0) {
            if ((i4 & 24576) == 0) {
                jVar2 = jVar;
                if (i0Var3.g(jVar2)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i6 |= i11;
            }
            i12 = i5 & 32;
            if (i12 != 0) {
                if ((196608 & i4) == 0) {
                    i13 = i3;
                    if (i0Var3.e(i13)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i14;
                }
                i15 = i6 | 14155776;
                if ((4793491 & i15) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var3.Z(i15 & 1, z2)) {
                    i0Var3.e0();
                    if ((i4 & 1) != 0) {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    } else {
                        if (i22 != 0) {
                            qVar2 = n.b;
                        }
                        if (i7 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i8;
                        }
                        if (i10 != 0) {
                            jVar4 = null;
                        } else {
                            jVar4 = jVar2;
                        }
                        if (i12 != 0) {
                            i13 = 1;
                        }
                        i19 = i18;
                        jVar5 = jVar4;
                        z4 = true;
                    }
                    q qVar16 = qVar2;
                    int i2117 = i13;
                    i0Var3.t();
                    jC = b1Var.c();
                    i0Var3.j0(1076531830);
                    g0Var = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    if (b1Var.equals(g0Var.u)) {
                        String upperCase13 = str.toUpperCase(Locale.ROOT);
                        upperCase13.getClass();
                        str2 = upperCase13;
                    } else {
                        str2 = str;
                    }
                    if (z4) {
                        i0Var3.j0(1578870530);
                        b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                        i0Var3.s(false);
                        i0Var2 = i0Var3;
                        i20 = i15;
                    } else {
                        i0Var3.j0(1578871128);
                        if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                            i0Var3.j0(1578872905);
                            i0Var3.j0(-843438364);
                            i0Var3.j0(468356887);
                            wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                                jC = in.swiggy.android.dls.compose.theme.a.s0;
                                i0Var3.s(false);
                            } else {
                                jC = in.swiggy.android.dls.compose.theme.a.Y;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var3.j0(1578873443);
                        }
                        i0Var3.s(false);
                        i20 = i15;
                        i0Var2 = i0Var3;
                        b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.text.style.j jVar18 = jVar5;
                    int i2118 = i19;
                    String str15 = str2;
                    androidx.compose.runtime.i0 i0Var16 = i0Var2;
                    in.swiggy.android.commons.utils.c.p(str15, qVar16, 0L, 0L, null, 0L, jVar18, 0L, i2117, false, i2118, 0, null, b1VarB, false, i0Var16, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                    i0Var = i0Var16;
                    qVar3 = qVar16;
                    jVar3 = jVar18;
                    i17 = i2117;
                    i16 = i2118;
                    z3 = z4;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                    z3 = z;
                    qVar3 = qVar2;
                    i16 = i8;
                    jVar3 = jVar2;
                    i17 = i13;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i13 = i3;
            i15 = i6 | 14155776;
            if ((4793491 & i15) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var3.Z(i15 & 1, z2)) {
                i0Var3.e0();
                if ((i4 & 1) != 0) {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                } else {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                }
                q qVar17 = qVar2;
                int i2119 = i13;
                i0Var3.t();
                jC = b1Var.c();
                i0Var3.j0(1076531830);
                g0Var = (g0) i0Var3.k(l0.f44793a);
                i0Var3.s(false);
                if (b1Var.equals(g0Var.u)) {
                    String upperCase14 = str.toUpperCase(Locale.ROOT);
                    upperCase14.getClass();
                    str2 = upperCase14;
                } else {
                    str2 = str;
                }
                if (z4) {
                    i0Var3.j0(1578870530);
                    b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                    i20 = i15;
                } else {
                    i0Var3.j0(1578871128);
                    if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                        i0Var3.j0(1578872905);
                        i0Var3.j0(-843438364);
                        i0Var3.j0(468356887);
                        wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                            jC = in.swiggy.android.dls.compose.theme.a.s0;
                            i0Var3.s(false);
                        } else {
                            jC = in.swiggy.android.dls.compose.theme.a.Y;
                            i0Var3.s(false);
                        }
                    } else {
                        i0Var3.j0(1578873443);
                    }
                    i0Var3.s(false);
                    i20 = i15;
                    i0Var2 = i0Var3;
                    b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    i0Var2.s(false);
                }
                androidx.compose.ui.text.style.j jVar19 = jVar5;
                int i21110 = i19;
                String str16 = str2;
                androidx.compose.runtime.i0 i0Var17 = i0Var2;
                in.swiggy.android.commons.utils.c.p(str16, qVar17, 0L, 0L, null, 0L, jVar19, 0L, i2119, false, i21110, 0, null, b1VarB, false, i0Var17, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                i0Var = i0Var17;
                qVar3 = qVar17;
                jVar3 = jVar19;
                i17 = i2119;
                i16 = i21110;
                z3 = z4;
            } else {
                i0Var = i0Var3;
                i0Var.c0();
                z3 = z;
                qVar3 = qVar2;
                i16 = i8;
                jVar3 = jVar2;
                i17 = i13;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 24576;
        jVar2 = jVar;
        i12 = i5 & 32;
        if (i12 != 0) {
            if ((196608 & i4) == 0) {
                i13 = i3;
                if (i0Var3.e(i13)) {
                    i14 = 131072;
                } else {
                    i14 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i14;
            }
            i15 = i6 | 14155776;
            if ((4793491 & i15) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var3.Z(i15 & 1, z2)) {
                i0Var3.e0();
                if ((i4 & 1) != 0) {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                } else {
                    if (i22 != 0) {
                        qVar2 = n.b;
                    }
                    if (i7 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i8;
                    }
                    if (i10 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    if (i12 != 0) {
                        i13 = 1;
                    }
                    i19 = i18;
                    jVar5 = jVar4;
                    z4 = true;
                }
                q qVar18 = qVar2;
                int i21111 = i13;
                i0Var3.t();
                jC = b1Var.c();
                i0Var3.j0(1076531830);
                g0Var = (g0) i0Var3.k(l0.f44793a);
                i0Var3.s(false);
                if (b1Var.equals(g0Var.u)) {
                    String upperCase15 = str.toUpperCase(Locale.ROOT);
                    upperCase15.getClass();
                    str2 = upperCase15;
                } else {
                    str2 = str;
                }
                if (z4) {
                    i0Var3.j0(1578870530);
                    b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                    i20 = i15;
                } else {
                    i0Var3.j0(1578871128);
                    if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                        i0Var3.j0(1578872905);
                        i0Var3.j0(-843438364);
                        i0Var3.j0(468356887);
                        wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                            jC = in.swiggy.android.dls.compose.theme.a.s0;
                            i0Var3.s(false);
                        } else {
                            jC = in.swiggy.android.dls.compose.theme.a.Y;
                            i0Var3.s(false);
                        }
                    } else {
                        i0Var3.j0(1578873443);
                    }
                    i0Var3.s(false);
                    i20 = i15;
                    i0Var2 = i0Var3;
                    b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                    i0Var2.s(false);
                }
                androidx.compose.ui.text.style.j jVar110 = jVar5;
                int i21112 = i19;
                String str17 = str2;
                androidx.compose.runtime.i0 i0Var18 = i0Var2;
                in.swiggy.android.commons.utils.c.p(str17, qVar18, 0L, 0L, null, 0L, jVar110, 0L, i21111, false, i21112, 0, null, b1VarB, false, i0Var18, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
                i0Var = i0Var18;
                qVar3 = qVar18;
                jVar3 = jVar110;
                i17 = i21111;
                i16 = i21112;
                z3 = z4;
            } else {
                i0Var = i0Var3;
                i0Var.c0();
                z3 = z;
                qVar3 = qVar2;
                i16 = i8;
                jVar3 = jVar2;
                i17 = i13;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 196608;
        i13 = i3;
        i15 = i6 | 14155776;
        if ((4793491 & i15) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var3.Z(i15 & 1, z2)) {
            i0Var3.e0();
            if ((i4 & 1) != 0) {
                if (i22 != 0) {
                    qVar2 = n.b;
                }
                if (i7 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i8;
                }
                if (i10 != 0) {
                    jVar4 = null;
                } else {
                    jVar4 = jVar2;
                }
                if (i12 != 0) {
                    i13 = 1;
                }
                i19 = i18;
                jVar5 = jVar4;
                z4 = true;
            } else {
                if (i22 != 0) {
                    qVar2 = n.b;
                }
                if (i7 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i8;
                }
                if (i10 != 0) {
                    jVar4 = null;
                } else {
                    jVar4 = jVar2;
                }
                if (i12 != 0) {
                    i13 = 1;
                }
                i19 = i18;
                jVar5 = jVar4;
                z4 = true;
            }
            q qVar19 = qVar2;
            int i21113 = i13;
            i0Var3.t();
            jC = b1Var.c();
            i0Var3.j0(1076531830);
            g0Var = (g0) i0Var3.k(l0.f44793a);
            i0Var3.s(false);
            if (b1Var.equals(g0Var.u)) {
                String upperCase16 = str.toUpperCase(Locale.ROOT);
                upperCase16.getClass();
                str2 = upperCase16;
            } else {
                str2 = str;
            }
            if (z4) {
                i0Var3.j0(1578870530);
                b1VarB = in.swiggy.android.composer.common.g.k(b1Var, i0Var3);
                i0Var3.s(false);
                i0Var2 = i0Var3;
                i20 = i15;
            } else {
                i0Var3.j0(1578871128);
                if (androidx.compose.ui.graphics.a0.d(jC, androidx.compose.ui.graphics.a0.f7015k)) {
                    i0Var3.j0(1578872905);
                    i0Var3.j0(-843438364);
                    i0Var3.j0(468356887);
                    wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(false);
                    if (androidx.compose.ui.graphics.a0.d(wVar.Q1(), in.swiggy.android.dls.compose.theme.a.x0)) {
                        jC = in.swiggy.android.dls.compose.theme.a.s0;
                        i0Var3.s(false);
                    } else {
                        jC = in.swiggy.android.dls.compose.theme.a.Y;
                        i0Var3.s(false);
                    }
                } else {
                    i0Var3.j0(1578873443);
                }
                i0Var3.s(false);
                i20 = i15;
                i0Var2 = i0Var3;
                b1VarB = b1.b(b1Var, jC, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                i0Var2.s(false);
            }
            androidx.compose.ui.text.style.j jVar111 = jVar5;
            int i21114 = i19;
            String str18 = str2;
            androidx.compose.runtime.i0 i0Var19 = i0Var2;
            in.swiggy.android.commons.utils.c.p(str18, qVar19, 0L, 0L, null, 0L, jVar111, 0L, i21113, false, i21114, 0, null, b1VarB, false, i0Var19, (i20 & 112) | ((i20 << 3) & 234881024) | ((i20 << 15) & 1879048192), ((i20 >> 12) & 112) | (i20 & 7168), 185596);
            i0Var = i0Var19;
            qVar3 = qVar19;
            jVar3 = jVar111;
            i17 = i21113;
            i16 = i21114;
            z3 = z4;
        } else {
            i0Var = i0Var3;
            i0Var.c0();
            z3 = z;
            qVar3 = qVar2;
            i16 = i8;
            jVar3 = jVar2;
            i17 = i13;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.dls.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i.a(str, qVar3, b1Var, i16, jVar3, i17, z3, (androidx.compose.runtime.m) obj, j.t(i4 | 1), i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(in.swiggy.android.widget.search.error.compose.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1466228867);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z2.a(in.swiggy.android.widget.compose.kit.e.j(n2.f3607c, "disc_error_container"), null, false, androidx.compose.runtime.internal.g.d(-2001392941, new in.swiggy.android.widget.entity.masthead.compose.i(5, aVar, function0), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(aVar, function0, i2, 15);
        }
    }

    public static final void c(o oVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function0;
        boolean z2;
        o oVar2 = oVar;
        oVar2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-337435443);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(oVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarN = androidx.compose.foundation.layout.k.n(qVarE, 20.0f, 28.0f, 20.0f, 32.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            com.facebook.internal.x.g(oVar2.f84574a, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.facebook.internal.x.g(oVar2.b, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 50.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            q qVarThen = n2.o(nVar, 180.0f).then(new androidx.compose.foundation.layout.b1(androidx.compose.ui.b.n));
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen);
            i0Var.n0();
            if (i0Var.S) {
                function0 = function1;
                i0Var.l(function0);
            } else {
                function0 = function1;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(oVar2.f84575c, i0Var, 0), null, n2.o(nVar, 180.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            q qVarO = n2.o(nVar, 180.0f);
            long jI = com.google.android.gms.dynamite.f.b0(i0Var).I();
            long j2 = androidx.compose.ui.graphics.a0.f7014j;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            in.swiggy.android.dls.compose.utils.c.a(180.0f, 8.0f, 27654, 0, jI, j2, i0Var, qVarO);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            if (z) {
                z2 = false;
                oVar2 = oVar;
                i0Var.j0(-658054097);
            } else {
                i0Var.j0(-655109345);
                q qVarE2 = n2.e(nVar, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
                oVar2 = oVar;
                z2 = false;
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.b(0, i0Var, null, oVar2.f84576d);
                i0Var.s(true);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, oVar2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final void d(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3, androidx.compose.ui.text.style.k kVar, androidx.compose.runtime.m mVar, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        androidx.compose.ui.text.style.k kVar2;
        int i12;
        int i13;
        y1 y1VarW;
        int i14;
        int i15;
        Context context;
        boolean zG;
        Object objU;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(357691176);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i16 = i5 & 16;
        if (i16 == 0) {
            if ((i4 & 24576) == 0) {
                i7 = i2;
                i6 |= i0Var.e(i7) ? 16384 : 8192;
            }
            i8 = i5 & 32;
            if (i8 != 0) {
                if ((196608 & i4) == 0) {
                    i9 = i3;
                    if (i0Var.e(i9)) {
                        i10 = 131072;
                    } else {
                        i10 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i10;
                }
                i11 = i6 | 14155776;
                if ((4793491 & i11) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i11 & 1, z)) {
                    if (i16 != 0) {
                        i14 = 1;
                    } else {
                        i14 = i7;
                    }
                    if (i8 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i9;
                    }
                    androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1637004264, new in.swiggy.android.widget.im.cross.sell.compose.h(str, textStyleV2, textColor, qVar, i14, i15), i0Var), i0Var, 56);
                    kVar2 = androidx.compose.ui.text.style.k.b;
                    i13 = i14;
                    i12 = i15;
                } else {
                    i0Var.c0();
                    kVar2 = kVar;
                    i12 = i9;
                    i13 = i7;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new r0(str, textStyleV2, textColor, qVar, i13, i12, kVar2, i4, i5, 2);
                }
            }
            i6 |= 196608;
            i9 = i3;
            i11 = i6 | 14155776;
            if ((4793491 & i11) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i16 != 0) {
                    i14 = 1;
                } else {
                    i14 = i7;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                androidx.compose.runtime.z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var2);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var2.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1637004264, new in.swiggy.android.widget.im.cross.sell.compose.h(str, textStyleV2, textColor, qVar, i14, i15), i0Var), i0Var, 56);
                kVar2 = androidx.compose.ui.text.style.k.b;
                i13 = i14;
                i12 = i15;
            } else {
                i0Var.c0();
                kVar2 = kVar;
                i12 = i9;
                i13 = i7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r0(str, textStyleV2, textColor, qVar, i13, i12, kVar2, i4, i5, 2);
            }
        }
        i6 |= 24576;
        i7 = i2;
        i8 = i5 & 32;
        if (i8 != 0) {
            if ((196608 & i4) == 0) {
                i9 = i3;
                if (i0Var.e(i9)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i10;
            }
            i11 = i6 | 14155776;
            if ((4793491 & i11) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i11 & 1, z)) {
                if (i16 != 0) {
                    i14 = 1;
                } else {
                    i14 = i7;
                }
                if (i8 != 0) {
                    i15 = 1;
                } else {
                    i15 = i9;
                }
                androidx.compose.runtime.z2 z2Var3 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var3);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var3.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1637004264, new in.swiggy.android.widget.im.cross.sell.compose.h(str, textStyleV2, textColor, qVar, i14, i15), i0Var), i0Var, 56);
                kVar2 = androidx.compose.ui.text.style.k.b;
                i13 = i14;
                i12 = i15;
            } else {
                i0Var.c0();
                kVar2 = kVar;
                i12 = i9;
                i13 = i7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r0(str, textStyleV2, textColor, qVar, i13, i12, kVar2, i4, i5, 2);
            }
        }
        i6 |= 196608;
        i9 = i3;
        i11 = i6 | 14155776;
        if ((4793491 & i11) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i11 & 1, z)) {
            if (i16 != 0) {
                i14 = 1;
            } else {
                i14 = i7;
            }
            if (i8 != 0) {
                i15 = 1;
            } else {
                i15 = i9;
            }
            androidx.compose.runtime.z2 z2Var4 = AndroidCompositionLocals_androidKt.b;
            context = (Context) i0Var.k(z2Var4);
            zG = i0Var.g(context);
            objU = i0Var.U();
            if (zG) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            } else {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var4.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1637004264, new in.swiggy.android.widget.im.cross.sell.compose.h(str, textStyleV2, textColor, qVar, i14, i15), i0Var), i0Var, 56);
            kVar2 = androidx.compose.ui.text.style.k.b;
            i13 = i14;
            i12 = i15;
        } else {
            i0Var.c0();
            kVar2 = kVar;
            i12 = i9;
            i13 = i7;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r0(str, textStyleV2, textColor, qVar, i13, i12, kVar2, i4, i5, 2);
        }
    }

    public static final void e(String str, Integer num, q qVar, TextColor textColor, androidx.compose.runtime.m mVar, int i2, int i3) {
        q qVar2;
        int i4;
        q qVar3;
        String strZ;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1106569243);
        int i5 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(num) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i5 | (i0Var.g(qVar2) ? 256 : 128);
        }
        int i7 = i4 | (i0Var.e(textColor == null ? -1 : textColor.ordinal()) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i7 & 1, (i7 & 1171) != 1170)) {
            n nVar = n.b;
            q qVar4 = i6 != 0 ? nVar : qVar2;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            if (str.length() > 0) {
                i0Var.j0(1738855890);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.order_status, new Object[]{str}, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-1929992999);
                i0Var.s(false);
                strZ = "";
            }
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.p(strZ, 15);
                i0Var.t0(objU2);
            }
            q qVarA = androidx.compose.ui.semantics.r.a(qVar4, (Function1) objU2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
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
            q qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 102.0f, 1, androidx.compose.foundation.layout.k.o(nVar, ((Boolean) h1Var.getValue()).booleanValue() ? 0.0f : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14).then(new v2(androidx.compose.ui.b.f6888k)));
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            androidx.compose.ui.text.style.j jVar = new androidx.compose.ui.text.style.j(6);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(14, h1Var);
                i0Var.t0(objU3);
            }
            q qVar5 = qVar4;
            com.facebook.internal.x.g(str, textStyleV2, textColor, qVarU, 0, jVar, 1, false, (Function1) objU3, false, null, null, null, i0Var, (i7 & 14) | 102236208 | ((i7 >> 3) & 896), 0, 7824);
            i0Var = i0Var;
            if (num == null) {
                i0Var.j0(-1938906856);
            } else {
                i0Var.j0(-1938906855);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, ((Boolean) h1Var.getValue()).booleanValue() ? 4.0f : 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar3 = qVar5;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.p003super.savings.compose.c(str, num, qVar3, textColor, i2, i3);
        }
    }

    public static final void f(int i2, androidx.compose.runtime.m mVar, q qVar, String str) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(243645246);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar, 1.0f), "message"), 0, new androidx.compose.ui.text.style.j(3), 0, true, null, false, null, null, null, i0Var, (i3 & 14) | 12583344, 0, 8016);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 16);
        }
    }

    public static final void g(final in.swiggy.android.widget.search.error.compose.b bVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        final int i3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1014627952);
        int i4 = (i0Var2.g(bVar) ? 4 : 2) | i2 | (i0Var2.i(function0) ? 32 : 16);
        final int i5 = 0;
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            if (bVar != null) {
                in.swiggy.android.widget.search.error.compose.b bVar2 = bVar.f78120a.length() > 0 ? bVar : null;
                if (bVar2 != null) {
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(4.0f);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                    n nVar = n.b;
                    q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2.0f, fVarB, false, 0L, 0L, 24), fVarB), androidx.compose.ui.graphics.i0.b(bVar2.b), androidx.compose.ui.graphics.i0.b), false, null, new androidx.compose.ui.semantics.k(0), null, function0, 11);
                    boolean zG = i0Var2.g(bVar2) | ((i4 & 112) == 32);
                    Object objU = i0Var2.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new q0(3, bVar2, function0);
                        i0Var2.t0(objU);
                    }
                    q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarK, (Function1) objU), "disc_card_action_on_error");
                    z0 z0VarD = r.d(gVar, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    String upperCase = bVar2.f78120a.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    i3 = 1;
                    com.facebook.internal.x.g(upperCase, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.l(in.swiggy.android.widget.compose.kit.e.j(nVar, "disc_text_change_location"), 23.0f, 14.0f), 0, null, 0, true, null, false, null, null, null, i0Var2, 12583344, 0, 8048);
                    i0Var = i0Var2;
                    i0Var.s(true);
                }
            }
            y1 y1VarW = i0Var2.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2(bVar, function0, i2, i5) { // from class: in.swiggy.android.widget.search.error.compose.g

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f78129a;
                    public final /* synthetic */ b b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Function0 f78130c;

                    {
                        this.f78129a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = this.f78129a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                i.g(this.b, this.f78130c, mVar2, j.t(1));
                                break;
                            default:
                                i.g(this.b, this.f78130c, mVar2, j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                return;
            }
            return;
        }
        i0Var = i0Var2;
        i3 = 1;
        i0Var.c0();
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(bVar, function0, i2, i3) { // from class: in.swiggy.android.widget.search.error.compose.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78129a;
                public final /* synthetic */ b b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f78130c;

                {
                    this.f78129a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f78129a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            i.g(this.b, this.f78130c, mVar2, j.t(1));
                            break;
                        default:
                            i.g(this.b, this.f78130c, mVar2, j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(int i2, androidx.compose.runtime.m mVar, q qVar, String str) {
        q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2106403358);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            n nVar = n.b;
            com.facebook.internal.x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), EntityTileTextContainer.TITLE), 0, new androidx.compose.ui.text.style.j(3), 0, true, null, false, null, null, null, i0Var, (i3 & 14) | 12583344, 0, 8016);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar2, i2, 17);
        }
    }

    public static final void i(in.swiggy.android.widget.search.error.compose.d dVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1207950896);
        int i3 = (i0Var.g(dVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(32876935, new in.swiggy.android.widget.search.error.compose.f(dVar, function0, qVar), i0Var), i0Var, 54, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.search.error.compose.f(dVar, function0, qVar, i2);
        }
    }

    public static final void j(in.swiggy.android.widget.search.error.compose.a aVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        aVar.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1090123312);
        int i3 = i2 | (i0Var2.g(aVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            q qVarO = androidx.compose.foundation.layout.k.o(qVar.then(n2.f3607c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            b(aVar, function0, i0Var2, i3 & 126);
            String str = aVar.f78119f;
            if (str == null) {
                i0Var2.j0(42400971);
                i0Var2.s(false);
                i0Var = i0Var2;
                z = true;
            } else {
                i0Var2.j0(42400972);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                q qVarE = n2.e(n.b, 1.0f);
                i0Var2.j0(1043118094);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var);
                i0Var2.s(false);
                d0Var.getClass();
                com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVarE, 16.0f, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                i0Var = i0Var2;
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(aVar, function0, qVar, i2, 18);
        }
    }

    public static final long k(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final String n(int i2, String str) {
        str.getClass();
        if (StringsKt.L(str, '#')) {
            String str2 = (String) CollectionsKt.c0(StringsKt.d0(str, new char[]{'#'}));
            if (i2 == 0) {
                return w.k("#00", str2);
            }
            if (i2 == 10) {
                return w.k("#0A", str2);
            }
            if (i2 == 20) {
                return w.k("#33", str2);
            }
            if (i2 == 40) {
                return w.k("#66", str2);
            }
            if (i2 == 50) {
                return w.k("#80", str2);
            }
            if (i2 == 70) {
                return w.k("#B3", str2);
            }
            if (i2 == 72) {
                return w.k("#B8", str2);
            }
            if (i2 == 92) {
                return w.k("#EB", str2);
            }
        }
        return str;
    }

    public static Integer o(Address address, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.saveablecontexts.g gVar) {
        bVar.getClass();
        gVar.getClass();
        kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
        ArrayList arrayListB = gVar.b(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a, null, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            if (!Intrinsics.e(((Address) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.e(((Address) it.next()).getId(), address != null ? address.getId() : null)) {
                return Integer.valueOf(i2 + 1);
            }
            i2++;
        }
        i2 = -1;
        return Integer.valueOf(i2 + 1);
    }

    public static final void p(String str, ArrayList arrayList) {
        if (!str.equals("checkout") || arrayList == null) {
            return;
        }
        arrayList.clear();
    }

    public static final boolean q(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj != obj2 && !Intrinsics.e(obj, obj2)) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                        if (!q((Bundle) obj, (Bundle) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                        if (!kotlin.collections.t.b((Object[]) obj, (Object[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                        if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                        if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                        if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                        if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                        if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                        if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            return false;
                        }
                    } else if (!obj.equals(obj2)) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static final int r(Bundle bundle) {
        int iHashCode;
        Iterator<String> it = bundle.keySet().iterator();
        int i2 = 1;
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Bundle) {
                iHashCode = r((Bundle) obj);
            } else if (obj instanceof Object[]) {
                iHashCode = Arrays.deepHashCode((Object[]) obj);
            } else if (obj instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) obj);
            } else if (obj instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) obj);
            } else if (obj instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) obj);
            } else if (obj instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) obj);
            } else if (obj instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) obj);
            } else if (obj instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) obj);
            } else if (obj instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) obj);
            } else if (obj instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) obj);
            } else {
                iHashCode = obj != null ? obj.hashCode() : 0;
            }
            i2 = (i2 * 31) + iHashCode;
        }
        return i2;
    }

    public static final String s(String str) {
        if (str.equals("menu")) {
            return "source-attribution";
        }
        return str.equals("checkout") ? "cart-source-attribution" : "";
    }

    public static final long t(Map map) {
        map.getClass();
        Iterator it = map.values().iterator();
        long jMax = 0;
        while (it.hasNext()) {
            jMax = Math.max(jMax, ((com.moengage.core.internal.model.t) it.next()).b().f24497e.f22757a);
        }
        return jMax;
    }

    public static final Pair u(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        iFeatureFlags.getClass();
        if (!((in.swiggy.android.dependencyconfig.d) aVar).f()) {
            return null;
        }
        String value = iFeatureFlags.getValue("enable_deployment_type");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            return new Pair("x-deploymenttype", "web-app-canary");
        }
        return null;
    }

    public static GenericLoadingFragment v() {
        return new GenericLoadingFragment();
    }

    public static final String w(OrderStatus orderStatus) {
        orderStatus.getClass();
        return orderStatus instanceof OrderStatus.Unrecognized ? "UNRECOGNIZED" : orderStatus.toString();
    }

    public static final h x(com.facebook.appevents.codeless.internal.a aVar, View view, View view2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(i.class)) {
            return null;
        }
        try {
            return new h(aVar, view, view2);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, i.class);
            return null;
        }
    }

    public static final int y(in.swiggy.android.dagger.appanalytics.a aVar, String str) {
        if (str.equals("menu")) {
            return aVar.f39342l;
        }
        if (str.equals("checkout")) {
            return aVar.f39343m;
        }
        return 4;
    }

    public static final boolean z(Map map) {
        boolean z;
        map.getClass();
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) it.next();
            tVar.getClass();
            if (com.bumptech.glide.e.z(tVar) && com.bumptech.glide.e.K(tVar)) {
                z = true;
                break;
            }
        }
        Iterator it2 = map.values().iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            z2 |= ((com.moengage.core.internal.model.t) it2.next()).b().b.f24446c;
        }
        return z && z2;
    }

    public abstract Object B();

    public abstract void F(String str);
}
