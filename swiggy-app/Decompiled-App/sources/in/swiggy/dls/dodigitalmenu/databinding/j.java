package in.swiggy.dls.dodigitalmenu.databinding;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.imageview.ShapeableImageView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.WeakHashMap;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends z {
    public static final /* synthetic */ int B = 0;
    public long A;
    public final FrameLayout w;
    public final ShapeableImageView x;
    public final DlsTextView y;
    public in.swiggy.android.dodigitalmenu.model.m z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = frameLayout;
        this.x = shapeableImageView;
        this.y = dlsTextView;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (39 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodigitalmenu.model.m) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.model.m mVar) {
        this.z = mVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(39);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        Float f2;
        Float f3;
        LabelFont labelFont;
        int iE;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.dodigitalmenu.model.m mVar = this.z;
        long j5 = 3;
        long j6 = j2 & 3;
        if (j6 != 0) {
            if (mVar != null) {
                i4 = mVar.f45990i;
                i5 = mVar.f45988g;
                labelFont = mVar.f45984c;
                f2 = mVar.f45994m;
                i2 = mVar.f45987f;
                i3 = mVar.f45989h;
                z = mVar.n;
                j4 = 8;
                f3 = mVar.f45993l;
            } else {
                j4 = 8;
                i2 = 0;
                i3 = 0;
                z = false;
                i4 = 0;
                i5 = 0;
                f2 = null;
                f3 = null;
                labelFont = null;
            }
            if (j6 != 0) {
                j2 = z ? j2 | j4 : j2 | 4;
            }
        } else {
            j3 = 0;
            j5 = 3;
            j4 = 8;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            i5 = 0;
            f2 = null;
            f3 = null;
            labelFont = null;
        }
        String strConcat = ((j2 & j4) == j3 || mVar == null) ? null : mVar.f45991j;
        long j7 = j2 & j5;
        if (j7 == j3 || !z) {
            strConcat = null;
        }
        if (j7 != j3) {
            com.facebook.appevents.c.l0(this.w, i3);
            com.facebook.appevents.c.k0(this.w, i4);
            FrameLayout frameLayout = this.w;
            WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            frameLayout.getClass();
            if (strConcat == null || strConcat.length() == 0 || f3 == null || f3.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                frameLayout.setBackground(null);
                frameLayout.setPadding(0, 0, 0, 0);
            } else {
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    try {
                        if (!x.x(strConcat, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                            strConcat = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strConcat);
                        }
                        iE = androidx.core.graphics.b.e(Color.parseColor(strConcat), kotlin.ranges.r.d((int) ((f2 != null ? f2.floatValue() : 1.0f) * 255.0f), 0, 255));
                    } catch (Exception unused) {
                        iE = 0;
                    }
                    gradientDrawable.setStroke((int) TypedValue.applyDimension(1, f3.floatValue(), frameLayout.getResources().getDisplayMetrics()), iE);
                    gradientDrawable.setColor(0);
                    frameLayout.setBackground(gradientDrawable);
                    frameLayout.setPadding(0, 0, 0, 0);
                } catch (Exception unused2) {
                    frameLayout.setBackground(null);
                }
            }
            com.facebook.appevents.c.l0(this.x, i2);
            com.facebook.appevents.c.k0(this.x, i5);
            in.swiggy.android.mvvm.bindingadapters.b.l0(this.y, labelFont);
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
            this.A = 2L;
        }
        C();
    }
}
