package androidx.camera.core.imagecapture;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.d1;
import androidx.camera.camera2.internal.m0;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.a1;
import androidx.camera.core.b0;
import androidx.camera.core.b1;
import androidx.camera.core.d0;
import androidx.camera.core.i0;
import androidx.camera.core.imagecapture.k;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.n0;
import androidx.camera.core.impl.o0;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w1;
import androidx.camera.core.j1;
import androidx.camera.core.o1;
import androidx.camera.core.x0;
import androidx.core.view.d2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.c0;
import androidx.navigation.y;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.util.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.common.InputImage;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.u;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.filters.SearchResultFacetType;
import in.swiggy.android.compose.search.result.filters.a0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.print.api.IPrintApi;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchViewWithHeader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.s;
import org.json.JSONException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.google.android.exoplayer2.text.f, d0, in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f1363g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1364a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1368f;

    /* JADX WARN: Code duplicated, block: B:16:0x007d  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:35:0x0114  */
    /* JADX WARN: Code duplicated, block: B:36:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x01aa  */
    public k(n0 n0Var, Size size, boolean z) {
        int iIntValue;
        int i2;
        a aVar;
        boolean z2;
        androidx.camera.core.impl.j a1Var;
        androidx.core.util.a aVar2;
        r0 r0Var;
        boolean z3;
        List listAsList;
        final int i3 = 1;
        this.f1364a = 1;
        in.swiggy.android.nux.fragments.b.v();
        this.f1365c = n0Var;
        m0 m0Var = (m0) n0Var.i(w1.y0, null);
        if (m0Var == null) {
            d2.n((String) n0Var.i(androidx.camera.core.internal.l.J0, n0Var.toString()), "Implementation is missing option unpacker for ");
            throw null;
        }
        d1 d1Var = new d1();
        m0Var.a(n0Var, d1Var);
        this.f1366d = d1Var.d();
        final int i4 = 0;
        final k kVar = new k(i4);
        kVar.f1365c = null;
        kVar.f1368f = null;
        this.f1367e = kVar;
        Executor executor = (Executor) n0Var.i(androidx.camera.core.internal.g.I0, in.swiggy.android.dodineoutwidgets.di.a.t());
        Objects.requireNonNull(executor);
        final n nVar = new n(executor);
        this.f1368f = nVar;
        int iL = n0Var.l();
        Integer num = (Integer) n0Var.i(n0.f1503e, null);
        if (num == null) {
            Integer num2 = (Integer) n0Var.i(o0.i0, null);
            if (num2 == null || num2.intValue() != 4101) {
                iIntValue = 256;
            } else {
                i2 = 4101;
            }
            if (n0Var.i(n0.f1505g, null) == null) {
                defpackage.e.c();
                throw null;
            }
            androidx.camera.core.processing.e eVar = new androidx.camera.core.processing.e();
            androidx.camera.core.processing.e eVar2 = new androidx.camera.core.processing.e();
            aVar = new a(size, iL, i2, z, eVar, eVar2);
            this.b = aVar;
            if (((a) kVar.b) == null || ((defpackage.b) kVar.f1366d) != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            in.swiggy.android.feature.logout.a.o(z2, "CaptureNode does not support recreation yet.");
            kVar.b = aVar;
            a1Var = new a1(kVar, i3);
            int i5 = 4;
            final int i6 = 2;
            if (z) {
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(androidx.transition.h.x(size.getWidth(), size.getHeight(), iL, 4));
                kVar.f1368f = jVar;
                aVar2 = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
                    public final /* synthetic */ k b;

                    {
                        this.b = kVar;
                    }

                    @Override // androidx.core.util.a
                    public final void accept(Object obj) {
                        int i7 = i3;
                        boolean z4 = false;
                        k kVar2 = this.b;
                        switch (i7) {
                            case 0:
                                kVar2.C((o) obj);
                                break;
                            case 1:
                                o oVar = (o) obj;
                                kVar2.C(oVar);
                                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                                in.swiggy.android.feature.logout.a.o(((o) jVar2.f69783c) == null, "Pending request should be null");
                                jVar2.f69783c = oVar;
                                break;
                            default:
                                e eVar3 = (e) obj;
                                in.swiggy.android.nux.fragments.b.v();
                                o oVar2 = (o) kVar2.f1365c;
                                if (oVar2 != null && oVar2.f1383a == eVar3.f1351a) {
                                    ImageCaptureException imageCaptureException = eVar3.b;
                                    p pVar = oVar2.f1388g;
                                    f fVar = pVar.f1393a;
                                    in.swiggy.android.nux.fragments.b.v();
                                    if (!pVar.f1398g) {
                                        in.swiggy.android.nux.fragments.b.v();
                                        int i8 = fVar.f1352a;
                                        if (i8 > 0) {
                                            fVar.f1352a = i8 - 1;
                                            z4 = true;
                                        }
                                        if (!z4) {
                                            in.swiggy.android.nux.fragments.b.v();
                                            fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                        }
                                        pVar.a();
                                        pVar.f1396e.d(imageCaptureException);
                                        if (z4) {
                                            pVar.b.d(fVar);
                                        }
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                r0Var = jVar;
            } else {
                b1 b1Var = new b1(size.getWidth(), size.getHeight(), iL, 4);
                listAsList = Arrays.asList(a1Var, b1Var.b);
                if (listAsList.isEmpty()) {
                    a1Var = new androidx.camera.core.impl.l();
                } else if (listAsList.size() == 1) {
                    a1Var = (androidx.camera.core.impl.j) listAsList.get(0);
                } else {
                    a1Var = new androidx.camera.core.impl.k(listAsList);
                }
                aVar2 = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
                    public final /* synthetic */ k b;

                    {
                        this.b = kVar;
                    }

                    @Override // androidx.core.util.a
                    public final void accept(Object obj) {
                        int i7 = i4;
                        boolean z4 = false;
                        k kVar2 = this.b;
                        switch (i7) {
                            case 0:
                                kVar2.C((o) obj);
                                break;
                            case 1:
                                o oVar = (o) obj;
                                kVar2.C(oVar);
                                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                                in.swiggy.android.feature.logout.a.o(((o) jVar2.f69783c) == null, "Pending request should be null");
                                jVar2.f69783c = oVar;
                                break;
                            default:
                                e eVar3 = (e) obj;
                                in.swiggy.android.nux.fragments.b.v();
                                o oVar2 = (o) kVar2.f1365c;
                                if (oVar2 != null && oVar2.f1383a == eVar3.f1351a) {
                                    ImageCaptureException imageCaptureException = eVar3.b;
                                    p pVar = oVar2.f1388g;
                                    f fVar = pVar.f1393a;
                                    in.swiggy.android.nux.fragments.b.v();
                                    if (!pVar.f1398g) {
                                        in.swiggy.android.nux.fragments.b.v();
                                        int i8 = fVar.f1352a;
                                        if (i8 > 0) {
                                            fVar.f1352a = i8 - 1;
                                            z4 = true;
                                        }
                                        if (!z4) {
                                            in.swiggy.android.nux.fragments.b.v();
                                            fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                        }
                                        pVar.a();
                                        pVar.f1396e.d(imageCaptureException);
                                        if (z4) {
                                            pVar.b.d(fVar);
                                        }
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                r0Var = b1Var;
            }
            aVar.f1338a = a1Var;
            Surface surface = r0Var.getSurface();
            Objects.requireNonNull(surface);
            if (aVar.b == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            in.swiggy.android.feature.logout.a.o(z3, "The surface is already set.");
            aVar.b = new o1(surface, size, iL);
            kVar.f1366d = new defpackage.b(r0Var);
            int i7 = 3;
            r0Var.m(new b0(kVar, i7), in.swiggy.android.dodineoutwidgets.di.a.C());
            eVar.b = aVar2;
            eVar2.b = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
                public final /* synthetic */ k b;

                {
                    this.b = kVar;
                }

                @Override // androidx.core.util.a
                public final void accept(Object obj) {
                    int i8 = i6;
                    boolean z4 = false;
                    k kVar2 = this.b;
                    switch (i8) {
                        case 0:
                            kVar2.C((o) obj);
                            break;
                        case 1:
                            o oVar = (o) obj;
                            kVar2.C(oVar);
                            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                            in.swiggy.android.feature.logout.a.o(((o) jVar2.f69783c) == null, "Pending request should be null");
                            jVar2.f69783c = oVar;
                            break;
                        default:
                            e eVar3 = (e) obj;
                            in.swiggy.android.nux.fragments.b.v();
                            o oVar2 = (o) kVar2.f1365c;
                            if (oVar2 != null && oVar2.f1383a == eVar3.f1351a) {
                                ImageCaptureException imageCaptureException = eVar3.b;
                                p pVar = oVar2.f1388g;
                                f fVar = pVar.f1393a;
                                in.swiggy.android.nux.fragments.b.v();
                                if (!pVar.f1398g) {
                                    in.swiggy.android.nux.fragments.b.v();
                                    int i9 = fVar.f1352a;
                                    if (i9 > 0) {
                                        fVar.f1352a = i9 - 1;
                                        z4 = true;
                                    }
                                    if (!z4) {
                                        in.swiggy.android.nux.fragments.b.v();
                                        fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                    }
                                    pVar.a();
                                    pVar.f1396e.d(imageCaptureException);
                                    if (z4) {
                                        pVar.b.d(fVar);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            androidx.camera.core.processing.e eVar3 = new androidx.camera.core.processing.e();
            androidx.camera.core.processing.e eVar4 = new androidx.camera.core.processing.e();
            c cVar = new c(eVar3, eVar4, iL, i2);
            kVar.f1367e = cVar;
            nVar.f1373c = cVar;
            eVar3.b = new androidx.core.util.a() { // from class: androidx.camera.core.imagecapture.l
                @Override // androidx.core.util.a
                public final void accept(Object obj) throws Exception {
                    int i8 = i4;
                    final n nVar2 = nVar;
                    final d dVar = (d) obj;
                    switch (i8) {
                        case 0:
                            if (!dVar.f1350a.f1388g.f1398g) {
                                final int i9 = 1;
                                ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                    @Override // java.lang.Runnable
                                    public final void run() throws Exception {
                                        int i10 = i9;
                                        d dVar2 = dVar;
                                        n nVar3 = nVar2;
                                        switch (i10) {
                                            case 0:
                                                int i11 = ((c) nVar3.f1373c).f1349d;
                                                in.swiggy.android.feature.logout.a.j(i11 == 35 || i11 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i11);
                                                try {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                                } catch (Exception e2) {
                                                    dVar2.b.close();
                                                    in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                    return;
                                                }
                                                break;
                                            default:
                                                o oVar = dVar2.f1350a;
                                                try {
                                                    if (oVar.b == null) {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                    } else {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                    }
                                                } catch (ImageCaptureException e3) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                    return;
                                                } catch (OutOfMemoryError e4) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                    return;
                                                } catch (RuntimeException e5) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                    return;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                dVar.b.close();
                            }
                            break;
                        default:
                            if (!dVar.f1350a.f1388g.f1398g) {
                                final int i10 = 0;
                                ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                    @Override // java.lang.Runnable
                                    public final void run() throws Exception {
                                        int i11 = i10;
                                        d dVar2 = dVar;
                                        n nVar3 = nVar2;
                                        switch (i11) {
                                            case 0:
                                                int i12 = ((c) nVar3.f1373c).f1349d;
                                                in.swiggy.android.feature.logout.a.j(i12 == 35 || i12 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i12);
                                                try {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                                } catch (Exception e2) {
                                                    dVar2.b.close();
                                                    in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                    return;
                                                }
                                                break;
                                            default:
                                                o oVar = dVar2.f1350a;
                                                try {
                                                    if (oVar.b == null) {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                    } else {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                    }
                                                } catch (ImageCaptureException e3) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                    return;
                                                } catch (OutOfMemoryError e4) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                    return;
                                                } catch (RuntimeException e5) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                    return;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                in.swiggy.android.instamart_widgets.di.b.h0("ProcessingNode", "The postview image is closed due to request aborted");
                                dVar.b.close();
                            }
                            break;
                    }
                }
            };
            eVar4.b = new androidx.core.util.a() { // from class: androidx.camera.core.imagecapture.l
                @Override // androidx.core.util.a
                public final void accept(Object obj) throws Exception {
                    int i8 = i3;
                    final n nVar2 = nVar;
                    final d dVar = (d) obj;
                    switch (i8) {
                        case 0:
                            if (!dVar.f1350a.f1388g.f1398g) {
                                final int i9 = 1;
                                ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                    @Override // java.lang.Runnable
                                    public final void run() throws Exception {
                                        int i11 = i9;
                                        d dVar2 = dVar;
                                        n nVar3 = nVar2;
                                        switch (i11) {
                                            case 0:
                                                int i12 = ((c) nVar3.f1373c).f1349d;
                                                in.swiggy.android.feature.logout.a.j(i12 == 35 || i12 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i12);
                                                try {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                                } catch (Exception e2) {
                                                    dVar2.b.close();
                                                    in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                    return;
                                                }
                                                break;
                                            default:
                                                o oVar = dVar2.f1350a;
                                                try {
                                                    if (oVar.b == null) {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                    } else {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                    }
                                                } catch (ImageCaptureException e3) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                    return;
                                                } catch (OutOfMemoryError e4) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                    return;
                                                } catch (RuntimeException e5) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                    return;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                dVar.b.close();
                            }
                            break;
                        default:
                            if (!dVar.f1350a.f1388g.f1398g) {
                                final int i10 = 0;
                                ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                    @Override // java.lang.Runnable
                                    public final void run() throws Exception {
                                        int i11 = i10;
                                        d dVar2 = dVar;
                                        n nVar3 = nVar2;
                                        switch (i11) {
                                            case 0:
                                                int i12 = ((c) nVar3.f1373c).f1349d;
                                                in.swiggy.android.feature.logout.a.j(i12 == 35 || i12 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i12);
                                                try {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                                } catch (Exception e2) {
                                                    dVar2.b.close();
                                                    in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                    return;
                                                }
                                                break;
                                            default:
                                                o oVar = dVar2.f1350a;
                                                try {
                                                    if (oVar.b == null) {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                    } else {
                                                        in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                    }
                                                } catch (ImageCaptureException e3) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                    return;
                                                } catch (OutOfMemoryError e4) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                    return;
                                                } catch (RuntimeException e5) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                    return;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                in.swiggy.android.instamart_widgets.di.b.h0("ProcessingNode", "The postview image is closed due to request aborted");
                                dVar.b.close();
                            }
                            break;
                    }
                }
            };
            nVar.f1374d = new in.swiggy.android.commonsui.ui.fragment.e(i5);
            nVar.f1375e = new f.b((f1) nVar.f1382l, 8);
            nVar.f1378h = new com.moengage.core.internal.utils.a(i7);
            nVar.f1376f = new in.swiggy.android.commonsui.ui.fragment.e(i6);
            nVar.f1377g = new in.swiggy.android.commonsui.ui.fragment.e(i7);
            nVar.f1379i = new com.moengage.core.internal.utils.a(i5);
            nVar.f1381k = new in.swiggy.android.discovery.sheets.a(i6);
            if (iL != 35 || nVar.f1372a) {
                nVar.f1380j = new in.swiggy.android.discovery.sheets.a(i7);
            }
            return;
        }
        iIntValue = num.intValue();
        i2 = iIntValue;
        if (n0Var.i(n0.f1505g, null) == null) {
            defpackage.e.c();
            throw null;
        }
        androidx.camera.core.processing.e eVar5 = new androidx.camera.core.processing.e();
        androidx.camera.core.processing.e eVar6 = new androidx.camera.core.processing.e();
        aVar = new a(size, iL, i2, z, eVar5, eVar6);
        this.b = aVar;
        if (((a) kVar.b) == null) {
            z2 = false;
        } else {
            z2 = false;
        }
        in.swiggy.android.feature.logout.a.o(z2, "CaptureNode does not support recreation yet.");
        kVar.b = aVar;
        a1Var = new a1(kVar, i3);
        int i8 = 4;
        final int i9 = 2;
        if (z) {
            b1 b1Var2 = new b1(size.getWidth(), size.getHeight(), iL, 4);
            listAsList = Arrays.asList(a1Var, b1Var2.b);
            if (listAsList.isEmpty()) {
                a1Var = new androidx.camera.core.impl.l();
            } else if (listAsList.size() == 1) {
                a1Var = (androidx.camera.core.impl.j) listAsList.get(0);
            } else {
                a1Var = new androidx.camera.core.impl.k(listAsList);
            }
            aVar2 = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
                public final /* synthetic */ k b;

                {
                    this.b = kVar;
                }

                @Override // androidx.core.util.a
                public final void accept(Object obj) {
                    int i10 = i4;
                    boolean z4 = false;
                    k kVar2 = this.b;
                    switch (i10) {
                        case 0:
                            kVar2.C((o) obj);
                            break;
                        case 1:
                            o oVar = (o) obj;
                            kVar2.C(oVar);
                            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                            in.swiggy.android.feature.logout.a.o(((o) jVar2.f69783c) == null, "Pending request should be null");
                            jVar2.f69783c = oVar;
                            break;
                        default:
                            e eVar7 = (e) obj;
                            in.swiggy.android.nux.fragments.b.v();
                            o oVar2 = (o) kVar2.f1365c;
                            if (oVar2 != null && oVar2.f1383a == eVar7.f1351a) {
                                ImageCaptureException imageCaptureException = eVar7.b;
                                p pVar = oVar2.f1388g;
                                f fVar = pVar.f1393a;
                                in.swiggy.android.nux.fragments.b.v();
                                if (!pVar.f1398g) {
                                    in.swiggy.android.nux.fragments.b.v();
                                    int i11 = fVar.f1352a;
                                    if (i11 > 0) {
                                        fVar.f1352a = i11 - 1;
                                        z4 = true;
                                    }
                                    if (!z4) {
                                        in.swiggy.android.nux.fragments.b.v();
                                        fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                    }
                                    pVar.a();
                                    pVar.f1396e.d(imageCaptureException);
                                    if (z4) {
                                        pVar.b.d(fVar);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            r0Var = b1Var2;
        } else {
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(androidx.transition.h.x(size.getWidth(), size.getHeight(), iL, 4));
            kVar.f1368f = jVar2;
            aVar2 = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
                public final /* synthetic */ k b;

                {
                    this.b = kVar;
                }

                @Override // androidx.core.util.a
                public final void accept(Object obj) {
                    int i10 = i3;
                    boolean z4 = false;
                    k kVar2 = this.b;
                    switch (i10) {
                        case 0:
                            kVar2.C((o) obj);
                            break;
                        case 1:
                            o oVar = (o) obj;
                            kVar2.C(oVar);
                            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar3 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                            in.swiggy.android.feature.logout.a.o(((o) jVar3.f69783c) == null, "Pending request should be null");
                            jVar3.f69783c = oVar;
                            break;
                        default:
                            e eVar7 = (e) obj;
                            in.swiggy.android.nux.fragments.b.v();
                            o oVar2 = (o) kVar2.f1365c;
                            if (oVar2 != null && oVar2.f1383a == eVar7.f1351a) {
                                ImageCaptureException imageCaptureException = eVar7.b;
                                p pVar = oVar2.f1388g;
                                f fVar = pVar.f1393a;
                                in.swiggy.android.nux.fragments.b.v();
                                if (!pVar.f1398g) {
                                    in.swiggy.android.nux.fragments.b.v();
                                    int i11 = fVar.f1352a;
                                    if (i11 > 0) {
                                        fVar.f1352a = i11 - 1;
                                        z4 = true;
                                    }
                                    if (!z4) {
                                        in.swiggy.android.nux.fragments.b.v();
                                        fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                    }
                                    pVar.a();
                                    pVar.f1396e.d(imageCaptureException);
                                    if (z4) {
                                        pVar.b.d(fVar);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            r0Var = jVar2;
        }
        aVar.f1338a = a1Var;
        Surface surface2 = r0Var.getSurface();
        Objects.requireNonNull(surface2);
        if (aVar.b == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        in.swiggy.android.feature.logout.a.o(z3, "The surface is already set.");
        aVar.b = new o1(surface2, size, iL);
        kVar.f1366d = new defpackage.b(r0Var);
        int i10 = 3;
        r0Var.m(new b0(kVar, i10), in.swiggy.android.dodineoutwidgets.di.a.C());
        eVar5.b = aVar2;
        eVar6.b = new androidx.core.util.a(kVar) { // from class: androidx.camera.core.imagecapture.i
            public final /* synthetic */ k b;

            {
                this.b = kVar;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                int i11 = i9;
                boolean z4 = false;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        kVar2.C((o) obj);
                        break;
                    case 1:
                        o oVar = (o) obj;
                        kVar2.C(oVar);
                        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar3 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) kVar2.f1368f;
                        in.swiggy.android.feature.logout.a.o(((o) jVar3.f69783c) == null, "Pending request should be null");
                        jVar3.f69783c = oVar;
                        break;
                    default:
                        e eVar7 = (e) obj;
                        in.swiggy.android.nux.fragments.b.v();
                        o oVar2 = (o) kVar2.f1365c;
                        if (oVar2 != null && oVar2.f1383a == eVar7.f1351a) {
                            ImageCaptureException imageCaptureException = eVar7.b;
                            p pVar = oVar2.f1388g;
                            f fVar = pVar.f1393a;
                            in.swiggy.android.nux.fragments.b.v();
                            if (!pVar.f1398g) {
                                in.swiggy.android.nux.fragments.b.v();
                                int i12 = fVar.f1352a;
                                if (i12 > 0) {
                                    fVar.f1352a = i12 - 1;
                                    z4 = true;
                                }
                                if (!z4) {
                                    in.swiggy.android.nux.fragments.b.v();
                                    fVar.b.execute(new androidx.appcompat.app.q(10, fVar, imageCaptureException));
                                }
                                pVar.a();
                                pVar.f1396e.d(imageCaptureException);
                                if (z4) {
                                    pVar.b.d(fVar);
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        androidx.camera.core.processing.e eVar7 = new androidx.camera.core.processing.e();
        androidx.camera.core.processing.e eVar8 = new androidx.camera.core.processing.e();
        c cVar2 = new c(eVar7, eVar8, iL, i2);
        kVar.f1367e = cVar2;
        nVar.f1373c = cVar2;
        eVar7.b = new androidx.core.util.a() { // from class: androidx.camera.core.imagecapture.l
            @Override // androidx.core.util.a
            public final void accept(Object obj) throws Exception {
                int i11 = i4;
                final n nVar2 = nVar;
                final d dVar = (d) obj;
                switch (i11) {
                    case 0:
                        if (!dVar.f1350a.f1388g.f1398g) {
                            final int i12 = 1;
                            ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    int i13 = i12;
                                    d dVar2 = dVar;
                                    n nVar3 = nVar2;
                                    switch (i13) {
                                        case 0:
                                            int i14 = ((c) nVar3.f1373c).f1349d;
                                            in.swiggy.android.feature.logout.a.j(i14 == 35 || i14 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i14);
                                            try {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                            } catch (Exception e2) {
                                                dVar2.b.close();
                                                in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                return;
                                            }
                                            break;
                                        default:
                                            o oVar = dVar2.f1350a;
                                            try {
                                                if (oVar.b == null) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                } else {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                }
                                            } catch (ImageCaptureException e3) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                return;
                                            } catch (OutOfMemoryError e4) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                return;
                                            } catch (RuntimeException e5) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            dVar.b.close();
                        }
                        break;
                    default:
                        if (!dVar.f1350a.f1388g.f1398g) {
                            final int i13 = 0;
                            ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    int i14 = i13;
                                    d dVar2 = dVar;
                                    n nVar3 = nVar2;
                                    switch (i14) {
                                        case 0:
                                            int i15 = ((c) nVar3.f1373c).f1349d;
                                            in.swiggy.android.feature.logout.a.j(i15 == 35 || i15 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i15);
                                            try {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                            } catch (Exception e2) {
                                                dVar2.b.close();
                                                in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                return;
                                            }
                                            break;
                                        default:
                                            o oVar = dVar2.f1350a;
                                            try {
                                                if (oVar.b == null) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                } else {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                }
                                            } catch (ImageCaptureException e3) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                return;
                                            } catch (OutOfMemoryError e4) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                return;
                                            } catch (RuntimeException e5) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            in.swiggy.android.instamart_widgets.di.b.h0("ProcessingNode", "The postview image is closed due to request aborted");
                            dVar.b.close();
                        }
                        break;
                }
            }
        };
        eVar8.b = new androidx.core.util.a() { // from class: androidx.camera.core.imagecapture.l
            @Override // androidx.core.util.a
            public final void accept(Object obj) throws Exception {
                int i11 = i3;
                final n nVar2 = nVar;
                final d dVar = (d) obj;
                switch (i11) {
                    case 0:
                        if (!dVar.f1350a.f1388g.f1398g) {
                            final int i12 = 1;
                            ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    int i14 = i12;
                                    d dVar2 = dVar;
                                    n nVar3 = nVar2;
                                    switch (i14) {
                                        case 0:
                                            int i15 = ((c) nVar3.f1373c).f1349d;
                                            in.swiggy.android.feature.logout.a.j(i15 == 35 || i15 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i15);
                                            try {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                            } catch (Exception e2) {
                                                dVar2.b.close();
                                                in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                return;
                                            }
                                            break;
                                        default:
                                            o oVar = dVar2.f1350a;
                                            try {
                                                if (oVar.b == null) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                } else {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                }
                                            } catch (ImageCaptureException e3) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                return;
                                            } catch (OutOfMemoryError e4) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                return;
                                            } catch (RuntimeException e5) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            dVar.b.close();
                        }
                        break;
                    default:
                        if (!dVar.f1350a.f1388g.f1398g) {
                            final int i13 = 0;
                            ((Executor) nVar2.b).execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m
                                @Override // java.lang.Runnable
                                public final void run() throws Exception {
                                    int i14 = i13;
                                    d dVar2 = dVar;
                                    n nVar3 = nVar2;
                                    switch (i14) {
                                        case 0:
                                            int i15 = ((c) nVar3.f1373c).f1349d;
                                            in.swiggy.android.feature.logout.a.j(i15 == 35 || i15 == 256, "Postview only support YUV and JPEG output formats. Output format: " + i15);
                                            try {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(7, dVar2.f1350a, (Bitmap) ((in.swiggy.android.discovery.sheets.a) nVar3.f1381k).C((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) nVar3.f1374d).mo2apply(dVar2))));
                                            } catch (Exception e2) {
                                                dVar2.b.close();
                                                in.swiggy.android.instamart_widgets.di.b.v("ProcessingNode", "process postview input packet failed.", e2);
                                                return;
                                            }
                                            break;
                                        default:
                                            o oVar = dVar2.f1350a;
                                            try {
                                                if (oVar.b == null) {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(5, oVar, nVar3.f(dVar2)));
                                                } else {
                                                    in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(6, oVar, nVar3.g(dVar2)));
                                                }
                                            } catch (ImageCaptureException e3) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, e3));
                                                return;
                                            } catch (OutOfMemoryError e4) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed due to low memory.", e4)));
                                                return;
                                            } catch (RuntimeException e5) {
                                                in.swiggy.android.dodineoutwidgets.di.a.C().execute(new androidx.appcompat.app.q(8, oVar, new ImageCaptureException("Processing failed.", e5)));
                                                return;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            in.swiggy.android.instamart_widgets.di.b.h0("ProcessingNode", "The postview image is closed due to request aborted");
                            dVar.b.close();
                        }
                        break;
                }
            }
        };
        nVar.f1374d = new in.swiggy.android.commonsui.ui.fragment.e(i8);
        nVar.f1375e = new f.b((f1) nVar.f1382l, 8);
        nVar.f1378h = new com.moengage.core.internal.utils.a(i10);
        nVar.f1376f = new in.swiggy.android.commonsui.ui.fragment.e(i9);
        nVar.f1377g = new in.swiggy.android.commonsui.ui.fragment.e(i10);
        nVar.f1379i = new com.moengage.core.internal.utils.a(i8);
        nVar.f1381k = new in.swiggy.android.discovery.sheets.a(i9);
        if (iL != 35) {
        }
        nVar.f1380j = new in.swiggy.android.discovery.sheets.a(i10);
    }

    public static void G(k kVar, int i2) {
        ArrayList arrayList = (ArrayList) kVar.f1368f;
        arrayList.clear();
        arrayList.add(new y(i2, null));
        if (((c0) kVar.b) != null) {
            kVar.M();
        }
    }

    public static a0 L(in.swiggy.android.tejas.feature.listing.facets.model.d dVar) {
        Facet facetA = dVar.a();
        return new a0(facetA.getId(), facetA.getValue(), facetA.getTitle(), facetA.getOperator(), facetA.getSubtitle(), facetA.getSelected(), facetA.getOpenFilter(), facetA.getFacetType() == MultiLevelFacetType.FACET_TYPE_FIXED ? SearchResultFacetType.Fixed : SearchResultFacetType.Quick, facetA.getIcon(), facetA.getSelectedIcon(), facetA.getRanking());
    }

    public static final void z(AnalyticsData analyticsData, k kVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, boolean z, Function2 function2, Function0 function0) {
        String string;
        if (((Boolean) function0.invoke()).booleanValue()) {
            AnalyticsData analyticsData2 = dVar.getAnalyticsData();
            if (analyticsData2 == null) {
                if (analyticsData != null) {
                    String string2 = ((in.swiggy.android.mvvm.services.k) kVar.f1365c).getString(in.swiggy.android.filters.h.filter);
                    String title = dVar.a().getTitle();
                    string2.getClass();
                    title.getClass();
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("facetName", string2);
                        jsonObject.addProperty("facetValue", title);
                        string = jsonObject.toString();
                        string.getClass();
                    } catch (JSONException e2) {
                        w.g(e2.getMessage());
                        string = "-";
                    }
                    analyticsData2 = analyticsData.copyWithModifiedValue(string);
                } else {
                    analyticsData2 = null;
                }
            }
            if (analyticsData2 != null) {
                kVar.E(analyticsData2, i2, false);
            }
            if (((Boolean) function0.invoke()).booleanValue()) {
                kVar.getClass();
                function2.invoke(L(dVar), Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    public void A() {
        Throwable th;
        Cursor cursor;
        com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) this.f1368f;
        com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f1367e;
        com.moengage.core.internal.storage.database.g gVar2 = (com.moengage.core.internal.storage.database.g) this.f1366d;
        t tVar = (t) this.f1365c;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 29), 7);
            Cursor cursorB2 = gVar2.b("PUSH_REPOST_CAMPAIGNS", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.c.b, null, null, 0, 60));
            if (cursorB2 != null) {
                try {
                    if (cursorB2.moveToFirst()) {
                        do {
                            com.moengage.pushbase.internal.model.d dVarT = ((com.airbnb.lottie.network.f) this.b).t(cursorB2);
                            if (dVarT != null) {
                                gVar.a("PUSH_REPOST_CAMPAIGNS", fVar.s(dVarT));
                            }
                        } while (cursorB2.moveToNext());
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(this, 0), 7);
                    if (cursorB2 != null) {
                        cursorB2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorB2;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(this, 1), 4);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th3) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th3;
                    }
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(this, 0), 7);
                if (cursorB2 != null) {
                    cursorB2.close();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 26), 7);
            cursorB = gVar2.b("CAMPAIGNLIST", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.c.f24586a, null, null, 0, 60));
            if (cursorB != null && cursorB.moveToFirst()) {
                do {
                    String string = cursorB.getString(1);
                    string.getClass();
                    long j2 = cursorB.getLong(2);
                    String string2 = cursorB.getString(4);
                    long j3 = cursorB.getLong(3);
                    fVar.getClass();
                    gVar.a("CAMPAIGNLIST", com.airbnb.lottie.network.f.r(j2, j3, string, string2));
                } while (cursorB.moveToNext());
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.action.c(this, 27), 7);
            if (cursorB == null) {
            }
        } catch (Throwable th5) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th5, null, new com.moengage.pushbase.internal.action.c(this, 28), 4);
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    public void B(x0 x0Var) {
        in.swiggy.android.nux.fragments.b.v();
        if (((o) this.f1365c) == null) {
            in.swiggy.android.instamart_widgets.di.b.h0("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + x0Var);
            x0Var.close();
            return;
        }
        if (((Integer) x0Var.T0().b().f1534a.get(((o) this.f1365c).f1389h)) == null) {
            in.swiggy.android.instamart_widgets.di.b.h0("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            x0Var.close();
            return;
        }
        in.swiggy.android.nux.fragments.b.v();
        c cVar = (c) this.f1367e;
        Objects.requireNonNull(cVar);
        cVar.f1347a.accept(new d((o) this.f1365c, x0Var));
        o oVar = (o) this.f1365c;
        this.f1365c = null;
        p pVar = oVar.f1388g;
        int i2 = oVar.f1392k;
        if (i2 != -1 && i2 != 100) {
            oVar.f1392k = 100;
            in.swiggy.android.nux.fragments.b.v();
            if (!pVar.f1398g) {
                f fVar = pVar.f1393a;
                fVar.b.execute(new androidx.activity.o(fVar, 7));
            }
        }
        in.swiggy.android.nux.fragments.b.v();
        if (pVar.f1398g) {
            return;
        }
        if (!pVar.f1399h) {
            pVar.b();
        }
        pVar.f1396e.b(null);
    }

    public void C(o oVar) {
        in.swiggy.android.nux.fragments.b.v();
        int i2 = 0;
        in.swiggy.android.feature.logout.a.o(oVar.f1390i.size() == 1, "only one capture stage is supported.");
        in.swiggy.android.feature.logout.a.o(r() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f1365c = oVar;
        com.google.common.util.concurrent.j jVar = oVar.f1391j;
        jVar.addListener(new androidx.camera.core.impl.utils.futures.j(i2, jVar, new in.swiggy.android.widget.compact.item.compose.factory.j(this, oVar)), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    public void D(boolean z) {
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) this.f1365c;
        if (z) {
            hVar.z.setVisibility(8);
            hVar.y.setVisibility(0);
        }
    }

    public void E(AnalyticsData analyticsData, int i2, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) this.f1367e).s(analyticsData.getScreenName(), z ? analyticsData.getImpressionObjectName() : analyticsData.getClickObjectName(), analyticsData.getValue(), i2, analyticsData.getContext(), analyticsData.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f1367e;
        if (z) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    public void F(Bundle bundle) {
        ((Intent) this.f1367e).putExtra("android-support-nav:controller:deepLinkExtras", bundle);
    }

    public void H(boolean z) {
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) this.f1365c;
        DlsTextView couponCodeTextView = z ? hVar.x.getCouponCodeTextView() : hVar.w.getCouponCodeTextView();
        couponCodeTextView.post(new androidx.camera.camera2.internal.w1(couponCodeTextView, z, this, 4));
    }

    public void I(boolean z) {
        in.swiggy.android.commonapp.databinding.h hVar = (in.swiggy.android.commonapp.databinding.h) this.f1365c;
        Resources resources = hVar.f10142e.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(z ? in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width_v2 : in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(z ? in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height_v2 : in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(in.swiggy.android.commonapp.f.dimen_1_5dp);
        Space space = hVar.C;
        space.getClass();
        ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        int i2 = dimensionPixelSize3 * 2;
        ((ViewGroup.MarginLayoutParams) eVar).width = dimensionPixelSize + i2;
        ((ViewGroup.MarginLayoutParams) eVar).height = dimensionPixelSize2 + i2;
        space.setLayoutParams(eVar);
    }

    public void J(boolean z, boolean z2) {
        FrameLayout frameLayout = ((in.swiggy.android.commonapp.databinding.h) this.f1365c).E;
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.feature.scratchCards.ui.k(frameLayout, this, z, z2));
    }

    public in.swiggy.android.dls.tilt.c K(boolean z, boolean z2, boolean z3, in.swiggy.android.dls.tilt.c cVar) {
        in.swiggy.android.feature.scratchCards.model.c cVar2 = ((in.swiggy.android.feature.scratchCards.model.f) this.f1367e).f50090h;
        if (!cVar2.f50073a) {
            return cVar;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = cVar;
        DlsCkScratchViewWithHeader dlsCkScratchViewWithHeader = ((in.swiggy.android.commonapp.databinding.h) this.f1365c).H;
        dlsCkScratchViewWithHeader.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.feature.scratchCards.ui.l(dlsCkScratchViewWithHeader, z2, z3, z, ref$ObjectRef, cVar2, this));
        return (in.swiggy.android.dls.tilt.c) ref$ObjectRef.f87429a;
    }

    public void M() {
        Iterator it = ((ArrayList) this.f1368f).iterator();
        while (it.hasNext()) {
            int i2 = ((y) it.next()).f11108a;
            if (q(i2) == null) {
                int i3 = androidx.navigation.a0.f10942f;
                com.google.gson.internal.c.o(defpackage.w.v("Navigation destination ", com.facebook.appevents.f.w((androidx.compose.ui.text.font.a) this.f1366d, i2), " cannot be found in the navigation graph "), (c0) this.b);
                return;
            }
        }
    }

    public void a(coil3.fetch.h hVar, kotlin.jvm.internal.f fVar) {
        ((ArrayList) this.b).add(new androidx.activity.compose.g(12, hVar, fVar));
    }

    @Override // androidx.camera.core.d0
    public void analyze(x0 x0Var) throws Exception {
        in.swiggy.android.docamerapaybill.fragments.d dVar = (in.swiggy.android.docamerapaybill.fragments.d) this.f1365c;
        i0 i0Var = (i0) this.f1366d;
        CameraFragment cameraFragment = (CameraFragment) this.f1367e;
        Handler handler = (Handler) this.b;
        ExecutorService executorService = (ExecutorService) this.f1368f;
        j1 j1Var = (j1) x0Var;
        try {
            Image image = ((androidx.camera.core.a0) x0Var).b.getImage();
            if (image == null) {
                ((androidx.camera.core.a0) x0Var).close();
                return;
            }
            InputImage inputImage = (InputImage) dVar.f45386a.invoke(image, Integer.valueOf(((j1) x0Var).f1698e.c()));
            inputImage.getClass();
            com.google.android.gms.tasks.q qVarG = BarcodeScanning.getClient().process(inputImage).g(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new androidx.activity.compose.c(i0Var, cameraFragment, handler, executorService, this, 7), 17));
            qVarG.e(com.google.android.gms.tasks.j.f21803a, new in.swiggy.android.docamerapaybill.fragments.a(1));
            qVarG.addOnCompleteListener(new in.swiggy.android.dash.timeline.list.viewModel.component.n(j1Var, 18));
        } catch (Exception e2) {
            dVar.b.invoke(e2);
            ((androidx.camera.core.a0) x0Var).close();
        }
    }

    public void b(coil3.map.a aVar, kotlin.jvm.internal.f fVar) {
        ((ArrayList) this.f1366d).add(new Pair(aVar, fVar));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f1364a) {
            case 26:
                k0 k0Var = (k0) this.f1365c;
                String str = (String) this.f1366d;
                String str2 = (String) this.f1367e;
                in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) this.b;
                k0Var.S(str, str2, aVar.f57477a, false);
                k0Var.j(aVar.f57477a);
                break;
            default:
                ((in.swiggy.android.foodcartcommons.services.b) this.f1368f).N((MenuItem) this.f1365c, (Restaurant) this.f1366d, (MenuComboItem) this.f1367e, (String) this.b);
                break;
        }
    }

    public void d(int i2, Bundle bundle) {
        ((ArrayList) this.f1368f).add(new y(i2, bundle));
        if (((c0) this.b) != null) {
            M();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f1364a) {
            case 26:
                ((k0) this.f1365c).S((String) this.f1368f, (String) this.f1367e, ((in.swiggy.android.mrocrouton.a) this.b).f57477a, false);
                break;
            default:
                ((in.swiggy.android.foodcartcommons.services.b) this.f1368f).f51321m = false;
                break;
        }
    }

    public void f() {
        RecyclerView recyclerView = (RecyclerView) this.f1365c;
        View view = (View) this.f1366d;
        int i2 = 0;
        boolean z = view.getVisibility() == 0;
        int height = view.getHeight();
        if (height <= 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            height = layoutParams != null ? layoutParams.height : 0;
            if (height < 0) {
                height = 0;
            }
        }
        int height2 = recyclerView.getHeight();
        if (z) {
            if (height < 0) {
                height = 0;
            }
            if (height != 0 && (height2 <= 0 || height < height2 * 0.95f)) {
                i2 = height;
            }
        }
        in.swiggy.android.commonsui.utils.recyclerview.a aVar = (in.swiggy.android.commonsui.utils.recyclerview.a) this.f1367e;
        if (aVar.b == i2) {
            return;
        }
        aVar.b = i2;
        recyclerView.X();
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        long[] jArr = (long[]) this.f1366d;
        int iB = x.b(jArr, j2, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void h() {
        RecyclerView recyclerView = (RecyclerView) this.f1365c;
        recyclerView.h((in.swiggy.android.commonsui.utils.recyclerview.a) this.f1367e);
        ((View) this.f1366d).addOnLayoutChangeListener((in.swiggy.android.foodcart.partialcart.g) this.b);
        recyclerView.addOnLayoutChangeListener((in.swiggy.android.foodcart.partialcart.g) this.f1368f);
        f();
    }

    public androidx.camera.core.impl.e i() {
        String strConcat = ((h0) this.f1365c) == null ? " surface" : "";
        if (((List) this.f1366d) == null) {
            strConcat = strConcat.concat(" sharedSurfaces");
        }
        if (((Integer) this.f1367e) == null) {
            strConcat = strConcat.concat(" mirrorMode");
        }
        if (((Integer) this.b) == null) {
            strConcat = strConcat.concat(" surfaceGroupId");
        }
        if (((androidx.camera.core.w) this.f1368f) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (strConcat.isEmpty()) {
            return new androidx.camera.core.impl.e((h0) this.f1365c, (List) this.f1366d, ((Integer) this.f1367e).intValue(), ((Integer) this.b).intValue(), (androidx.camera.core.w) this.f1368f);
        }
        defpackage.e.f("Missing required properties:".concat(strConcat));
        return null;
    }

    public androidx.camera.core.impl.g j() {
        String strConcat = ((Size) this.f1365c) == null ? " resolution" : "";
        if (((androidx.camera.core.w) this.f1366d) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (((Range) this.f1367e) == null) {
            strConcat = strConcat.concat(" expectedFrameRateRange");
        }
        if (((Boolean) this.f1368f) == null) {
            strConcat = strConcat.concat(" zslDisabled");
        }
        if (strConcat.isEmpty()) {
            return new androidx.camera.core.impl.g((Size) this.f1365c, (androidx.camera.core.w) this.f1366d, (Range) this.f1367e, (e0) this.b, ((Boolean) this.f1368f).booleanValue());
        }
        defpackage.e.f("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        com.google.android.exoplayer2.text.ttml.e eVar = (com.google.android.exoplayer2.text.ttml.e) this.f1365c;
        Map map = (Map) this.f1367e;
        HashMap map2 = (HashMap) this.b;
        HashMap map3 = (HashMap) this.f1368f;
        ArrayList<android.util.Pair> arrayList = new ArrayList();
        eVar.g(j2, eVar.f19165h, arrayList);
        TreeMap treeMap = new TreeMap();
        eVar.i(j2, false, eVar.f19165h, treeMap);
        eVar.h(j2, map, map2, eVar.f19165h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (android.util.Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                com.google.android.exoplayer2.text.ttml.f fVar = (com.google.android.exoplayer2.text.ttml.f) map2.get(pair.first);
                fVar.getClass();
                arrayList2.add(new com.google.android.exoplayer2.text.b(null, null, null, bitmapDecodeByteArray, fVar.f19172c, 0, fVar.f19174e, fVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f19175f, fVar.f19176g, false, -16777216, fVar.f19179j, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            com.google.android.exoplayer2.text.ttml.f fVar2 = (com.google.android.exoplayer2.text.ttml.f) map2.get(entry.getKey());
            fVar2.getClass();
            com.google.android.exoplayer2.text.a aVar = (com.google.android.exoplayer2.text.a) entry.getValue();
            CharSequence charSequence = aVar.f18980a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (com.google.android.exoplayer2.text.ttml.a aVar2 : (com.google.android.exoplayer2.text.ttml.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), com.google.android.exoplayer2.text.ttml.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f2 = fVar2.f19172c;
            int i10 = fVar2.f19173d;
            aVar.f18983e = f2;
            aVar.f18984f = i10;
            aVar.f18985g = fVar2.f19174e;
            aVar.f18986h = fVar2.b;
            aVar.f18990l = fVar2.f19175f;
            float f3 = fVar2.f19178i;
            int i11 = fVar2.f19177h;
            aVar.f18989k = f3;
            aVar.f18988j = i11;
            aVar.p = fVar2.f19179j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    public void l() {
        in.swiggy.android.nux.fragments.b.v();
        k kVar = (k) this.f1367e;
        kVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        a aVar = (a) kVar.b;
        Objects.requireNonNull(aVar);
        final defpackage.b bVar = (defpackage.b) kVar.f1366d;
        Objects.requireNonNull(bVar);
        o1 o1Var = aVar.b;
        Objects.requireNonNull(o1Var);
        o1Var.a();
        o1 o1Var2 = aVar.b;
        Objects.requireNonNull(o1Var2);
        final int i2 = 0;
        androidx.camera.core.impl.utils.futures.k.d(o1Var2.f1465e).addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.j
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                defpackage.b bVar2 = bVar;
                switch (i3) {
                    case 0:
                        bVar2.c();
                        break;
                    default:
                        if (bVar2 != null) {
                            bVar2.c();
                        }
                        break;
                }
            }
        }, in.swiggy.android.dodineoutwidgets.di.a.C());
        o1 o1Var3 = aVar.f1339c;
        if (o1Var3 != null) {
            o1Var3.a();
            final int i3 = 1;
            final defpackage.b bVar2 = null;
            androidx.camera.core.impl.utils.futures.k.d(aVar.f1339c.f1465e).addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.j
                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    defpackage.b bVar3 = bVar2;
                    switch (i4) {
                        case 0:
                            bVar3.c();
                            break;
                        default:
                            if (bVar3 != null) {
                                bVar3.c();
                            }
                            break;
                    }
                }
            }, in.swiggy.android.dodineoutwidgets.di.a.C());
        }
        ((n) this.f1368f).getClass();
    }

    public void m(v vVar, v vVar2, androidx.camera.core.processing.m mVar, androidx.camera.core.processing.m mVar2, Map.Entry entry) {
        androidx.camera.core.processing.m mVar3 = (androidx.camera.core.processing.m) entry.getValue();
        androidx.camera.core.h hVar = new androidx.camera.core.h(mVar.f1806g.f1452a, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).f1748a.f1829d, mVar.f1802c ? vVar : null, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).f1748a.f1831f, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).f1748a.f1832g);
        androidx.camera.core.h hVar2 = new androidx.camera.core.h(mVar2.f1806g.f1452a, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).b.f1829d, mVar2.f1802c ? vVar2 : null, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).b.f1831f, ((androidx.camera.core.processing.concurrent.a) entry.getKey()).b.f1832g);
        int i2 = ((androidx.camera.core.processing.concurrent.a) entry.getKey()).f1748a.f1828c;
        mVar3.getClass();
        in.swiggy.android.nux.fragments.b.v();
        mVar3.a();
        in.swiggy.android.feature.logout.a.o(!mVar3.f1809j, "Consumer can only be linked once.");
        mVar3.f1809j = true;
        androidx.camera.core.processing.l lVar = mVar3.f1811l;
        androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(lVar.c(), new androidx.camera.core.processing.k(mVar3, lVar, i2, hVar, hVar2), in.swiggy.android.dodineoutwidgets.di.a.C());
        bVarF.addListener(new androidx.camera.core.impl.utils.futures.j(0, bVarF, new in.swiggy.android.mndutils.n(2, this, mVar3)), in.swiggy.android.dodineoutwidgets.di.a.C());
    }

    public androidx.core.app.j1 n() {
        ArrayList arrayList = (ArrayList) this.f1368f;
        Intent intent = (Intent) this.f1367e;
        c0 c0Var = (c0) this.b;
        if (c0Var == null) {
            defpackage.e.f("You must call setGraph() before constructing the deep link");
            return null;
        }
        if (arrayList.isEmpty()) {
            defpackage.e.f("You must call setDestination() or addDestination() before constructing the deep link");
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        androidx.navigation.a0 a0Var = null;
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                intent.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt.D0(arrayList2));
                intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList3);
                androidx.core.app.j1 j1Var = new androidx.core.app.j1((Context) this.f1365c);
                j1Var.a(new Intent(intent));
                ArrayList arrayList4 = j1Var.f9627a;
                int size = arrayList4.size();
                while (i2 < size) {
                    Intent intent2 = (Intent) arrayList4.get(i2);
                    if (intent2 != null) {
                        intent2.putExtra("android-support-nav:controller:deepLinkIntent", intent);
                    }
                    i2++;
                }
                return j1Var;
            }
            y yVar = (y) it.next();
            int i3 = yVar.f11108a;
            Bundle bundle = yVar.b;
            androidx.navigation.a0 a0VarQ = q(i3);
            if (a0VarQ == null) {
                int i4 = androidx.navigation.a0.f10942f;
                retrofit2.b.b("Navigation destination ", com.facebook.appevents.f.w((androidx.compose.ui.text.font.a) this.f1366d, i3), " cannot be found in the navigation graph ", c0Var);
                return null;
            }
            int[] iArrB = a0VarQ.b(a0Var);
            int length = iArrB.length;
            while (i2 < length) {
                arrayList2.add(Integer.valueOf(iArrB[i2]));
                arrayList3.add(bundle);
                i2++;
            }
            a0Var = a0VarQ;
        }
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        return ((long[]) this.f1366d)[i2];
    }

    public void p() {
        ((View) this.f1366d).removeOnLayoutChangeListener((in.swiggy.android.foodcart.partialcart.g) this.b);
        RecyclerView recyclerView = (RecyclerView) this.f1365c;
        recyclerView.removeOnLayoutChangeListener((in.swiggy.android.foodcart.partialcart.g) this.f1368f);
        in.swiggy.android.commonsui.utils.recyclerview.a aVar = (in.swiggy.android.commonsui.utils.recyclerview.a) this.f1367e;
        recyclerView.l0(aVar);
        aVar.b = 0;
    }

    public androidx.navigation.a0 q(int i2) {
        kotlin.collections.r rVar = new kotlin.collections.r();
        c0 c0Var = (c0) this.b;
        c0Var.getClass();
        rVar.addLast(c0Var);
        while (!rVar.isEmpty()) {
            androidx.navigation.a0 a0Var = (androidx.navigation.a0) rVar.removeFirst();
            if (a0Var.b.f11041e == i2) {
                return a0Var;
            }
            if (a0Var instanceof c0) {
                Iterator it = ((c0) a0Var).iterator();
                while (true) {
                    androidx.navigation.internal.k kVar = (androidx.navigation.internal.k) it;
                    if (kVar.hasNext()) {
                        rVar.addLast((androidx.navigation.a0) kVar.next());
                    }
                }
            }
        }
        return null;
    }

    public int r() {
        int iL;
        in.swiggy.android.nux.fragments.b.v();
        in.swiggy.android.feature.logout.a.o(((defpackage.b) this.f1366d) != null, "The ImageReader is not initialized.");
        defpackage.b bVar = (defpackage.b) this.f1366d;
        synchronized (bVar.f12927c) {
            iL = ((r0) bVar.f12928d).l() - bVar.f12926a;
        }
        return iL;
    }

    public kotlinx.coroutines.flow.n s(String str, double d2, double d3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarH = ((in.swiggy.android.instamart.api.b) this.f1365c).h(str, str6, str7, str8, String.valueOf(d2), String.valueOf(d3), str2, str3, str4, str5, str9);
        in.swiggy.android.instamart.transformers.b bVar = (in.swiggy.android.instamart.transformers.b) this.f1366d;
        bVar.c("cross_sell", str5 == null ? "" : str5, in.swiggy.android.widget.clustercard.di.a.k(new Pair[]{new Pair("complimentary_item.product_id", str), new Pair("complimentary_item.l1_category_id", str6), new Pair("complimentary_item.l2_category_id", str7), new Pair("lat", String.valueOf(d2)), new Pair("lng", String.valueOf(d3)), new Pair("pod_id", str2), new Pair("sec_pod_id", str3)}, null));
        return in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarH, (in.swiggy.android.tejas.api.c) this.f1367e, bVar, (in.swiggy.android.instamart.transformers.a) this.b, (in.swiggy.android.dodigitalmenu.transformers.c) this.f1368f, null, 66);
    }

    public in.swiggy.android.mvvm.services.k t() {
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.f1365c;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public in.swiggy.android.analytics.interfaces.a u() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.f1367e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public in.swiggy.android.repositories.interfaces.a v() {
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return ((long[]) this.f1366d).length;
    }

    public void x(String str) {
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.b;
        ScratchCardsActivity scratchCardsActivity = (ScratchCardsActivity) this.f1366d;
        str.getClass();
        try {
            Object systemService = scratchCardsActivity.getSystemService("clipboard");
            systemService.getClass();
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(FirebaseAnalytics.Param.COUPON, str));
            Drawable drawable = scratchCardsActivity.getDrawable(u.green_tick_circular);
            in.swiggy.dls.componentkit.snackbar.helpers.e eVar = (in.swiggy.dls.componentkit.snackbar.helpers.e) this.f1368f;
            if (eVar != null) {
                eVar.b();
            }
            if (drawable != null) {
                String string = kVar.getString(in.swiggy.android.commonapp.m.coupon_code_copy_toast_title);
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(string, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.feature.rating.sampling.ui.c(2)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, new in.swiggy.android.dls.a(string, kVar.getString(in.swiggy.android.commonapp.m.coupon_code_copy_toast_action)), 84);
                View view = ((in.swiggy.android.commonapp.databinding.h) this.f1365c).f10142e;
                view.getClass();
                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                this.f1368f = eVarE;
                eVarE.c();
            }
        } catch (Exception e2) {
            w.l("ScratchCardsActivity", e2);
        }
    }

    public void y(String str, HashMap map) {
        FragmentActivity fragmentActivity;
        if (str == null || (fragmentActivity = (FragmentActivity) this.b) == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        uri.getClass();
        if (kotlin.text.x.q(uri.getScheme(), "swiggydiners", true) && kotlin.text.x.q(uri.getHost(), "pay", true)) {
            str = ((in.swiggy.android.dodigitalmenu.viewmodel.e0) ((DoDigitalMenuFragment) this.f1368f).u1()).h4(str);
        }
        Uri uri2 = Uri.parse(str);
        Intent intent = new Intent(fragmentActivity, (Class<?>) DoDigitalMenuActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(in.swiggy.android.tejas.utils.e.b(uri2, map));
        intent.addFlags(603979776);
        ((in.swiggy.android.deeplink.c) this.f1367e).a(intent, (AppCompatActivity) fragmentActivity, true);
    }

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f1364a = i2;
        this.f1365c = obj;
        this.f1366d = obj2;
        this.f1367e = obj3;
        this.b = obj4;
        this.f1368f = obj5;
    }

    public k(RecyclerView recyclerView, View view) {
        this.f1364a = 25;
        recyclerView.getClass();
        view.getClass();
        this.f1365c = recyclerView;
        this.f1366d = view;
        final byte b = 0;
        final int i2 = 1;
        in.swiggy.android.commonsui.utils.recyclerview.a aVar = new in.swiggy.android.commonsui.utils.recyclerview.a(b, i2);
        aVar.b = 0;
        this.f1367e = aVar;
        this.b = new View.OnLayoutChangeListener(this) { // from class: in.swiggy.android.foodcart.partialcart.g
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                int i11 = b;
                k kVar = this.b;
                switch (i11) {
                    case 0:
                        kVar.f();
                        break;
                    default:
                        kVar.f();
                        break;
                }
            }
        };
        this.f1368f = new View.OnLayoutChangeListener(this) { // from class: in.swiggy.android.foodcart.partialcart.g
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                int i11 = i2;
                k kVar = this.b;
                switch (i11) {
                    case 0:
                        kVar.f();
                        break;
                    default:
                        kVar.f();
                        break;
                }
            }
        };
    }

    public k(in.swiggy.android.analytics.interfaces.a aVar) {
        this.f1364a = 23;
        aVar.getClass();
        this.f1365c = aVar;
        this.b = "";
        this.f1368f = "";
    }

    public k(in.swiggy.android.tejas.feature.order.history.b bVar, in.swiggy.android.accounts.order.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.e eVar) {
        this.f1364a = 15;
        cVar.getClass();
        cVar2.getClass();
        this.f1365c = bVar;
        this.f1366d = bVar2;
        this.f1367e = cVar;
        this.b = cVar2;
        this.f1368f = eVar;
    }

    public k(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.swiggylocation.base.a aVar3) {
        this.f1364a = 22;
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f1365c = dVar;
        this.f1366d = aVar;
        this.f1367e = bVar;
        this.b = aVar2;
        this.f1368f = aVar3;
    }

    public k(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.transformers.b bVar2, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, in.swiggy.android.dodigitalmenu.transformers.c cVar2) {
        this.f1364a = 28;
        cVar.getClass();
        this.f1365c = bVar;
        this.f1366d = bVar2;
        this.f1367e = cVar;
        this.b = aVar;
        this.f1368f = cVar2;
        aVar.b = bVar2.f54155c;
    }

    public k(IPrintApi iPrintApi, in.swiggy.android.instamart.transformers.b bVar, in.swiggy.android.tejas.api.c cVar, in.swiggy.android.instamart.transformers.a aVar, in.swiggy.android.dodigitalmenu.transformers.c cVar2) {
        this.f1364a = 29;
        iPrintApi.getClass();
        cVar.getClass();
        this.f1365c = iPrintApi;
        this.f1366d = bVar;
        this.f1367e = cVar;
        this.b = aVar;
        this.f1368f = cVar2;
        aVar.b = bVar.f54155c;
    }

    public k(in.swiggy.android.dodigitalmenu.navigator.d dVar, in.swiggy.android.discovery.services.a aVar, LifecycleOwner lifecycleOwner, in.swiggy.android.deeplink.c cVar, FragmentActivity fragmentActivity, DoDigitalMenuFragment doDigitalMenuFragment) {
        this.f1364a = 21;
        aVar.getClass();
        lifecycleOwner.getClass();
        cVar.getClass();
        this.f1365c = aVar;
        this.f1366d = lifecycleOwner;
        this.f1367e = cVar;
        this.b = fragmentActivity;
        this.f1368f = doDigitalMenuFragment;
    }

    public k(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.i iVar) {
        this.f1364a = 16;
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        this.f1365c = kVar;
        this.f1366d = cVar;
        this.f1367e = aVar;
        this.b = sharedPreferences;
        this.f1368f = new in.swiggy.android.dls.imageloading.a(new in.swiggy.android.commonapp.search.compose.result.filters.i(0), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.PASSIVE, null, 2));
    }

    public k(String str, List list, in.swiggy.android.accounts.components.ui.header.c cVar, io.ktor.client.plugins.api.c cVar2, in.swiggy.android.commonapp.search.compose.result.filters.e eVar) {
        this.f1364a = 18;
        str.getClass();
        list.getClass();
        this.f1365c = str;
        this.f1366d = list;
        this.f1367e = cVar;
        this.b = cVar2;
        this.f1368f = eVar;
    }

    public k(Context context, t tVar, t tVar2, com.moengage.core.internal.storage.database.g gVar, com.moengage.core.internal.storage.database.g gVar2) {
        this.f1364a = 12;
        context.getClass();
        tVar.getClass();
        tVar2.getClass();
        gVar.getClass();
        gVar2.getClass();
        this.f1365c = tVar2;
        this.f1366d = gVar;
        this.f1367e = gVar2;
        this.b = new com.airbnb.lottie.network.f(context, tVar);
        this.f1368f = new com.airbnb.lottie.network.f(context, tVar2);
    }

    public k(in.swiggy.android.commonapp.databinding.h hVar, ScratchCardsActivity scratchCardsActivity, in.swiggy.android.feature.scratchCards.model.f fVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f1364a = 24;
        hVar.getClass();
        fVar.getClass();
        kVar.getClass();
        this.f1365c = hVar;
        this.f1366d = scratchCardsActivity;
        this.f1367e = fVar;
        this.b = kVar;
    }

    public k(com.google.android.exoplayer2.text.ttml.e eVar, HashMap map, HashMap map2, HashMap map3) {
        this.f1364a = 10;
        this.f1365c = eVar;
        this.b = map2;
        this.f1368f = map3;
        this.f1367e = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i2 = 0;
        eVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        this.f1366d = jArr;
    }

    public k() {
        this.f1364a = 11;
        this.f1365c = new Path();
        this.f1366d = new Path();
        this.f1367e = new Path();
        this.b = com.google.android.material.shape.p.f22350a;
    }

    public k(androidx.navigation.q qVar) {
        Intent launchIntentForPackage;
        this.f1364a = 5;
        qVar.getClass();
        Context context = qVar.f11080a;
        this.f1365c = context;
        this.f1366d = new androidx.compose.ui.text.font.a(context, false);
        Activity activity = (Activity) s.h(s.m(kotlin.sequences.q.c(new androidx.compose.ui.text.r0(6), context), new androidx.compose.ui.text.r0(7)));
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.f1367e = launchIntentForPackage;
        this.f1368f = new ArrayList();
        this.b = qVar.b.h();
    }

    public k(androidx.compose.ui.text.b1 b1Var, androidx.compose.ui.text.b1 b1Var2, androidx.compose.ui.text.b1 b1Var3, androidx.compose.ui.text.b1 b1Var4, androidx.compose.ui.text.b1 b1Var5, androidx.compose.ui.text.b1 b1Var6, androidx.compose.ui.text.b1 b1Var7) {
        this.f1364a = 19;
        this.f1365c = b1Var;
        this.f1366d = b1Var2;
        this.f1367e = b1Var4;
        this.b = b1Var5;
        this.f1368f = b1Var7;
    }

    public k(v vVar, v vVar2, androidx.camera.core.processing.o oVar) {
        this.f1364a = 4;
        this.f1366d = vVar;
        this.f1367e = vVar2;
        this.f1365c = oVar;
    }

    public /* synthetic */ k(int i2) {
        this.f1364a = i2;
    }

    public k(coil3.d dVar) {
        this.f1364a = 6;
        this.f1365c = CollectionsKt.G0(dVar.f13521a);
        this.f1366d = CollectionsKt.G0(dVar.b);
        this.f1367e = CollectionsKt.G0(dVar.f13522c);
        List list = (List) dVar.f13525f.getF87262a();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new androidx.activity.e((Pair) it.next(), 25));
        }
        this.b = arrayList;
        List list2 = (List) dVar.f13526g.getF87262a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new coil3.c((coil3.decode.h) it2.next(), 0));
        }
        this.f1368f = arrayList2;
    }

    public k(com.google.android.exoplayer2.upstream.r rVar, com.google.android.exoplayer2.extractor.h hVar) {
        this.f1364a = 9;
        this.f1365c = rVar;
        this.f1366d = hVar;
        this.f1367e = new HashMap();
        this.b = new HashSet();
        this.f1368f = new HashMap();
    }

    public k(in.swiggy.android.foodcartcommons.services.b bVar, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str) {
        this.f1364a = 27;
        this.f1368f = bVar;
        this.f1365c = menuItem;
        this.f1366d = restaurant;
        this.f1367e = menuComboItem;
        this.b = str;
    }
}
