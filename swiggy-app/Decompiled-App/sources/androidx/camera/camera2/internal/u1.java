package androidx.camera.camera2.internal;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.foundation.text.selection.CrossStatus;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.dls.componentkit.eatapp.DynamicBanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 implements androidx.camera.core.impl.r0, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1237a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1239d;

    public u1(androidx.camera.camera2.internal.compat.l lVar) {
        boolean z = false;
        this.f1237a = 0;
        this.f1238c = lVar;
        this.f1239d = androidx.camera.camera2.internal.compat.params.d.c(lVar);
        int[] iArr = (int[]) lVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.b = z;
    }

    public static void A(HashSet hashSet, androidx.camera.core.w wVar, androidx.camera.camera2.internal.compat.params.d dVar) {
        in.swiggy.android.feature.logout.a.o(!hashSet.isEmpty(), "Cannot update already-empty constraints.");
        Set setA = ((androidx.camera.camera2.internal.compat.params.c) dVar.f982a).a(wVar);
        if (setA.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setA);
        if (hashSet.isEmpty()) {
            androidx.core.view.d2.k("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  ", wVar, "\nConstraints:\n  ", TextUtils.join("\n  ", setA), "\nExisting constraints:\n  ", TextUtils.join("\n  ", hashSet2));
        }
    }

    public static boolean f(androidx.camera.core.w wVar, androidx.camera.core.w wVar2) {
        boolean zB = wVar2.b();
        int i2 = wVar2.f1951a;
        in.swiggy.android.feature.logout.a.o(zB, "Fully specified range is not actually fully specified.");
        int i3 = wVar.f1951a;
        if (i3 == 2 && i2 == 1) {
            return false;
        }
        if (i3 != 2 && i3 != 0 && i3 != i2) {
            return false;
        }
        int i4 = wVar.b;
        return i4 == 0 || i4 == wVar2.b;
    }

    public static boolean g(androidx.camera.core.w wVar, androidx.camera.core.w wVar2, HashSet hashSet) {
        if (hashSet.contains(wVar2)) {
            return f(wVar, wVar2);
        }
        in.swiggy.android.instamart_widgets.di.b.s("DynamicRangeResolver", "Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + wVar + "\nCandidate dynamic range:\n  " + wVar2);
        return false;
    }

    public static androidx.camera.core.w h(androidx.camera.core.w wVar, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (wVar.f1951a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            androidx.camera.core.w wVar2 = (androidx.camera.core.w) it.next();
            in.swiggy.android.feature.logout.a.n(wVar2, "Fully specified DynamicRange cannot be null.");
            int i2 = wVar2.f1951a;
            in.swiggy.android.feature.logout.a.o(wVar2.b(), "Fully specified DynamicRange must have fully defined encoding.");
            if (i2 != 1 && g(wVar, wVar2, hashSet)) {
                return wVar2;
            }
        }
        return null;
    }

    public static u1 w(char c2) {
        return new u1(new com.google.android.material.snackbar.e(new com.google.common.base.d(c2, 0), 5), false, (com.google.common.base.h) com.google.common.base.b.f22907d);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        Resources resources;
        Resources resources2;
        Resources resources3;
        DynamicBanner dynamicBanner = (DynamicBanner) this.f1239d;
        in.swiggy.android.widget_instamart_item.databinding.b0 b0Var = dynamicBanner.f80893a;
        ((ImageView) this.f1238c).setVisibility(4);
        if (this.b) {
            in.swiggy.dls.componentkit.eatapp.datamodel.a aVar = dynamicBanner.b;
            DisplayMetrics displayMetrics = null;
            if (aVar == null) {
                Intrinsics.l("model");
                throw null;
            }
            String str = aVar.f80896d.f45173a;
            if (str == null || str.length() == 0) {
                ImageView imageView = (ImageView) b0Var.f79029f;
                DlsTextView dlsTextView = (DlsTextView) b0Var.f79033j;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = 1;
                ((ImageView) b0Var.f79029f).setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
                androidx.constraintlayout.widget.e eVar = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
                if (eVar != null) {
                    Context context = dynamicBanner.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        displayMetrics = resources.getDisplayMetrics();
                    }
                    eVar.setMarginStart((int) TypedValue.applyDimension(1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, displayMetrics));
                    dlsTextView.setLayoutParams(eVar);
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) b0Var.f79029f;
            DlsTextView dlsTextView2 = (DlsTextView) b0Var.f79033j;
            ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
            Context context2 = dynamicBanner.getContext();
            layoutParams3.width = (int) TypedValue.applyDimension(1, 14.0f, (context2 == null || (resources3 = context2.getResources()) == null) ? null : resources3.getDisplayMetrics());
            ((ImageView) b0Var.f79029f).setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = dlsTextView2.getLayoutParams();
            androidx.constraintlayout.widget.e eVar2 = layoutParams4 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams4 : null;
            if (eVar2 != null) {
                Context context3 = dynamicBanner.getContext();
                if (context3 != null && (resources2 = context3.getResources()) != null) {
                    displayMetrics = resources2.getDisplayMetrics();
                }
                eVar2.setMarginStart((int) TypedValue.applyDimension(1, 4.0f, displayMetrics));
                dlsTextView2.setLayoutParams(eVar2);
            }
        }
    }

    @Override // androidx.camera.core.impl.r0
    public androidx.camera.core.x0 a() {
        Image imageAcquireLatestImage;
        synchronized (this.f1239d) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.f1238c).acquireLatestImage();
            } catch (RuntimeException e2) {
                if (!"ImageReaderContext is not initialized".equals(e2.getMessage())) {
                    throw e2;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new androidx.camera.core.a(imageAcquireLatestImage);
        }
    }

    @Override // androidx.camera.core.impl.r0
    public int b() {
        int imageFormat;
        synchronized (this.f1239d) {
            imageFormat = ((ImageReader) this.f1238c).getImageFormat();
        }
        return imageFormat;
    }

    public boolean c(long j2) {
        Object obj;
        List list = (List) ((in.swiggy.android.mndutils.n) this.f1239d).b;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.pointer.s) obj).f7568a, j2)) {
                break;
            }
            i2++;
        }
        androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
        if (sVar != null) {
            return sVar.f7574h;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.r0
    public void close() {
        synchronized (this.f1239d) {
            ((ImageReader) this.f1238c).close();
        }
    }

    @Override // androidx.camera.core.impl.r0
    public void d() {
        synchronized (this.f1239d) {
            this.b = true;
            ((ImageReader) this.f1238c).setOnImageAvailableListener(null, null);
        }
    }

    public boolean e(List list) {
        list.getClass();
        boolean zA = kotlin.collections.f0.A(list, new in.swiggy.android.feature.explicitSignals.helpers.c((in.swiggy.android.mvvm.base.a) this.f1239d, 1));
        in.swiggy.android.searchlanding.f fVar = (in.swiggy.android.searchlanding.f) this.f1238c;
        in.swiggy.android.mvvm.base.a aVar = null;
        if (fVar.equals(in.swiggy.android.searchlanding.d.f63667a)) {
            this.f1239d = null;
        } else if (fVar.equals(in.swiggy.android.searchlanding.e.f63668a)) {
            in.swiggy.android.searchlanding.b bVar = new in.swiggy.android.searchlanding.b();
            this.f1239d = null;
            aVar = bVar;
        } else {
            if (!(fVar instanceof in.swiggy.android.searchlanding.c)) {
                androidx.work.impl.model.p.j();
                return false;
            }
            aVar = ((in.swiggy.android.searchlanding.c) fVar).f63666a;
            this.f1239d = aVar;
        }
        if (aVar != null) {
            int size = list.size();
            if (1 <= size) {
                size = 1;
            }
            list.add(size, aVar);
            zA = true;
        }
        return in.swiggy.android.mxn.feature.dineout.entityTile.ui.f.P(list, aVar != null) || zA;
    }

    @Override // androidx.camera.core.impl.r0
    public int getHeight() {
        int height;
        synchronized (this.f1239d) {
            height = ((ImageReader) this.f1238c).getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.r0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f1239d) {
            surface = ((ImageReader) this.f1238c).getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.r0
    public int getWidth() {
        int width;
        synchronized (this.f1239d) {
            width = ((ImageReader) this.f1238c).getWidth();
        }
        return width;
    }

    public androidx.collection.u i() {
        return (androidx.collection.u) this.f1238c;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        Resources resources;
        Resources resources2;
        Resources resources3;
        ImageView imageView = (ImageView) this.f1238c;
        imageView.setVisibility(0);
        DynamicBanner dynamicBanner = (DynamicBanner) this.f1239d;
        in.swiggy.android.widget_instamart_item.databinding.b0 b0Var = dynamicBanner.f80893a;
        if (imageView.equals((ImageView) b0Var.f79032i)) {
            ((LinearLayout) b0Var.f79028e).setVisibility(0);
            ViewGroup.LayoutParams layoutParams = ((LinearLayout) b0Var.f79028e).getLayoutParams();
            DisplayMetrics displayMetrics = null;
            androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
            ViewGroup.LayoutParams layoutParams2 = ((ImageView) b0Var.f79032i).getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            in.swiggy.dls.componentkit.eatapp.datamodel.a aVar = dynamicBanner.b;
            if (aVar == null) {
                Intrinsics.l("model");
                throw null;
            }
            float f2 = aVar.f80900h.f80902c.f79672c;
            if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 18.0f;
            }
            if (eVar != null) {
                Context context = dynamicBanner.getContext();
                eVar.setMarginEnd((int) TypedValue.applyDimension(1, f2, (context == null || (resources3 = context.getResources()) == null) ? null : resources3.getDisplayMetrics()));
            }
            in.swiggy.dls.componentkit.eatapp.datamodel.a aVar2 = dynamicBanner.b;
            if (aVar2 == null) {
                Intrinsics.l("model");
                throw null;
            }
            float f3 = aVar2.f80900h.f80902c.b;
            if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 = 14.0f;
            }
            if (eVar != null) {
                Context context2 = dynamicBanner.getContext();
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = (int) TypedValue.applyDimension(1, f3, (context2 == null || (resources2 = context2.getResources()) == null) ? null : resources2.getDisplayMetrics());
            }
            in.swiggy.dls.componentkit.eatapp.datamodel.a aVar3 = dynamicBanner.b;
            if (aVar3 == null) {
                Intrinsics.l("model");
                throw null;
            }
            Float f4 = aVar3.f80900h.b;
            float fFloatValue = f4 != null ? f4.floatValue() : 0.0f;
            if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fFloatValue = 100.0f;
            }
            if (layoutParams3 != null) {
                Context context3 = dynamicBanner.getContext();
                if (context3 != null && (resources = context3.getResources()) != null) {
                    displayMetrics = resources.getDisplayMetrics();
                }
                layoutParams3.width = (int) TypedValue.applyDimension(1, fFloatValue, displayMetrics);
            }
            if (((LinearLayout) b0Var.f79028e).getLayoutParams() != null && eVar != null) {
                ((LinearLayout) b0Var.f79028e).setLayoutParams(eVar);
            }
            if (((ImageView) b0Var.f79032i).getLayoutParams() == null || layoutParams3 == null) {
                return;
            }
            ((ImageView) b0Var.f79032i).setLayoutParams(layoutParams3);
        }
    }

    public CrossStatus k() {
        androidx.collection.i iVar = (androidx.collection.i) this.f1239d;
        int i2 = iVar.b;
        int i3 = iVar.f2146c;
        if (i2 < i3) {
            return CrossStatus.NOT_CROSSED;
        }
        return i2 > i3 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
    }

    @Override // androidx.camera.core.impl.r0
    public int l() {
        int maxImages;
        synchronized (this.f1239d) {
            maxImages = ((ImageReader) this.f1238c).getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.r0
    public void m(final androidx.camera.core.impl.q0 q0Var, final Executor executor) {
        synchronized (this.f1239d) {
            this.b = false;
            ((ImageReader) this.f1238c).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    androidx.camera.camera2.internal.u1 u1Var = this.f1297a;
                    Executor executor2 = executor;
                    androidx.camera.core.impl.q0 q0Var2 = q0Var;
                    synchronized (u1Var.f1239d) {
                        try {
                            if (!u1Var.b) {
                                executor2.execute(new androidx.appcompat.app.q(1, u1Var, q0Var2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, androidx.camera.core.impl.utils.p.A());
        }
    }

    public androidx.collection.i n() {
        return (androidx.collection.i) this.f1239d;
    }

    @Override // androidx.camera.core.impl.r0
    public androidx.camera.core.x0 o() {
        Image imageAcquireNextImage;
        synchronized (this.f1239d) {
            try {
                imageAcquireNextImage = ((ImageReader) this.f1238c).acquireNextImage();
            } catch (RuntimeException e2) {
                if (!"ImageReaderContext is not initialized".equals(e2.getMessage())) {
                    throw e2;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new androidx.camera.core.a(imageAcquireNextImage);
        }
    }

    public MotionEvent p() {
        return (MotionEvent) ((in.swiggy.android.mndutils.n) this.f1239d).f57224c;
    }

    public androidx.compose.foundation.text.selection.t q() {
        return (androidx.compose.foundation.text.selection.t) this.f1238c;
    }

    public Boolean r() {
        return (Boolean) this.f1239d;
    }

    public androidx.collection.i s() {
        return (androidx.collection.i) this.f1239d;
    }

    public boolean t() {
        return this.b;
    }

    public String toString() {
        switch (this.f1237a) {
            case 2:
                return "SingleSelectionLayout(isStartHandle=" + this.b + ", crossed=" + k() + ", info=\n\t" + ((androidx.collection.i) this.f1239d) + ')';
            default:
                return super.toString();
        }
    }

    public boolean u() {
        return this.b;
    }

    public boolean v() {
        return this.b;
    }

    public void x() {
        com.google.android.exoplayer2.b bVar = (com.google.android.exoplayer2.b) this.f1239d;
        Context context = (Context) this.f1238c;
        if (this.b) {
            context.unregisterReceiver(bVar);
            this.b = false;
        }
    }

    public boolean y(u1 u1Var) {
        if (((androidx.compose.foundation.text.selection.t) this.f1238c) == null || u1Var == null || this.b != u1Var.b) {
            return true;
        }
        androidx.collection.i iVar = (androidx.collection.i) this.f1239d;
        androidx.collection.i iVar2 = (androidx.collection.i) u1Var.f1239d;
        return (iVar.b == iVar2.b && iVar.f2146c == iVar2.f2146c) ? false : true;
    }

    public List z(CharSequence charSequence) {
        charSequence.getClass();
        com.google.common.base.o oVar = new com.google.common.base.o((com.google.android.material.snackbar.e) this.f1239d, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (oVar.hasNext()) {
            arrayList.add((String) oVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public u1(androidx.collection.u uVar, in.swiggy.android.mndutils.n nVar) {
        this.f1237a = 3;
        this.f1238c = uVar;
        this.f1239d = nVar;
    }

    public u1(Context context, Handler handler, com.google.android.exoplayer2.b0 b0Var) {
        this.f1237a = 4;
        this.f1238c = context.getApplicationContext();
        this.f1239d = new com.google.android.exoplayer2.b(this, handler, b0Var);
    }

    public u1(androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        this.f1237a = 9;
        qVar.getClass();
        function0.getClass();
        this.b = z;
        this.f1238c = qVar;
        this.f1239d = function0;
    }

    public u1(ImageReader imageReader) {
        this.f1237a = 1;
        this.f1239d = new Object();
        this.b = true;
        this.f1238c = imageReader;
    }

    public u1(int i2) {
        this.f1237a = i2;
        switch (i2) {
            case 8:
                this.f1238c = in.swiggy.android.searchlanding.d.f63667a;
                break;
        }
    }

    public u1(com.google.android.material.snackbar.e eVar, boolean z, com.google.common.base.h hVar) {
        this.f1237a = 6;
        this.f1239d = eVar;
        this.b = z;
        this.f1238c = hVar;
    }

    public u1(ImageView imageView, boolean z, DynamicBanner dynamicBanner) {
        this.f1237a = 10;
        this.f1238c = imageView;
        this.b = z;
        this.f1239d = dynamicBanner;
    }

    public u1(boolean z, androidx.compose.foundation.text.selection.t tVar, androidx.collection.i iVar) {
        this.f1237a = 2;
        this.b = z;
        this.f1238c = tVar;
        this.f1239d = iVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(ListingCardEntity listingCardEntity) {
        this(listingCardEntity, false, (Boolean) null);
        this.f1237a = 7;
    }

    public u1(ListingCardEntity listingCardEntity, boolean z, Boolean bool) {
        this.f1237a = 7;
        listingCardEntity.getClass();
        this.f1238c = listingCardEntity;
        this.b = z;
        this.f1239d = bool;
    }
}
