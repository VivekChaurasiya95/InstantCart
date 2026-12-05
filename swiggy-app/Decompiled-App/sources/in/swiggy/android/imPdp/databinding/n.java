package in.swiggy.android.imPdp.databinding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imPdp.viewmodels.n0;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.ViewStyling;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends z {
    public long A;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public in.swiggy.android.imPdp.viewmodels.u y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.A = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.z = linearLayout;
        linearLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imPdp.viewmodels.u) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imPdp.viewmodels.u uVar) {
        this.y = uVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ViewStyling viewStyling;
        BackgroundGradient backgroundGradient;
        String str;
        String str2;
        ArrayList arrayList;
        ViewGroup.LayoutParams layoutParams;
        List<String> colors;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.u uVar = this.y;
        long j3 = j2 & 7;
        if (j3 == 0) {
            viewStyling = null;
            backgroundGradient = null;
            str = null;
            str2 = null;
        } else {
            ObservableField observableField = uVar != null ? uVar.B2 : null;
            R(0, observableField);
            n0 n0Var = observableField != null ? (n0) observableField.e() : null;
            if (n0Var != null) {
                backgroundGradient = n0Var.f52924e;
                str = n0Var.f52926g;
                str2 = n0Var.f52923d;
                viewStyling = n0Var.f52925f;
            } else {
                viewStyling = null;
                backgroundGradient = null;
                str = null;
                str2 = null;
            }
        }
        if (j3 != 0) {
            LinearLayout linearLayout = this.z;
            WeakHashMap weakHashMap = in.swiggy.android.imPdp.i.f52766a;
            linearLayout.getClass();
            if (backgroundGradient == null || (colors = backgroundGradient.getColors()) == null) {
                arrayList = null;
            } else {
                List<String> list = colors;
                arrayList = new ArrayList(b0.q(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.Z((String) it.next(), 0)));
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
            }
            if (arrayList == null) {
                linearLayout.setBackground(null);
            } else {
                float dimension = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                Drawable background = linearLayout.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable == null) {
                    gradientDrawable = new GradientDrawable();
                    linearLayout.setBackground(gradientDrawable);
                }
                gradientDrawable.setShape(0);
                gradientDrawable.setOrientation(backgroundGradient.getGradientDirection());
                gradientDrawable.setColors(arrayList.size() == 1 ? new int[]{((Number) CollectionsKt.U(arrayList)).intValue(), ((Number) CollectionsKt.U(arrayList)).intValue()} : CollectionsKt.D0(arrayList));
                gradientDrawable.setCornerRadii(new float[]{dimension, dimension, dimension, dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO});
            }
            AppCompatImageView appCompatImageView = this.w;
            appCompatImageView.getClass();
            if (viewStyling != null && (layoutParams = appCompatImageView.getLayoutParams()) != null) {
                float f2 = appCompatImageView.getResources().getDisplayMetrics().density;
                layoutParams.width = kotlin.math.c.b(viewStyling.getWidth() * f2);
                layoutParams.height = kotlin.math.c.b(viewStyling.getHeight() * f2);
                appCompatImageView.setLayoutParams(layoutParams);
            }
            com.google.android.play.core.splitinstall.l.K(this.w, str, BucketKey$BucketKeyValue.MODERATE_HIGH);
            com.bumptech.glide.d.y0(this.x, str2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        C();
    }
}
