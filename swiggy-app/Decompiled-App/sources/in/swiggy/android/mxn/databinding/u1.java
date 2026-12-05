package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_base.product.StylizedText;
import in.swiggy.android.view.SwiggyImageView;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public c1 A;
    public long B;
    public final SwiggyImageView w;
    public final DlsTextView x;
    public in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.obd_chevron, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = swiggyImageView;
        this.x = dlsTextView;
        this.B = -1L;
        swiggyImageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.z = linearLayout;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        long j3;
        int iQ;
        String str;
        String str2;
        String body;
        c1 c1Var;
        String normalTextColour;
        float dimension2;
        Object failure;
        boolean z;
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a aVar;
        StylizedText stylizedText;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a aVar2 = this.y;
        long j4 = j2 & 3;
        if (j4 != 0) {
            if (aVar2 != null) {
                aVar = aVar2.f59856d;
                z = aVar2.f59860h;
                iQ = com.facebook.appevents.internal.e.Q(z ? in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR : aVar.f59864c, 0);
                c1Var = this.A;
                if (c1Var == null) {
                    c1Var = new c1(7);
                    this.A = c1Var;
                }
                c1Var.b = aVar2;
            } else {
                z = false;
                iQ = 0;
                aVar = null;
                c1Var = null;
            }
            if (j4 != 0) {
                j2 |= z ? 40L : 20L;
            }
            if (aVar != null) {
                str = aVar.b;
                stylizedText = aVar.f59863a;
            } else {
                str = null;
                stylizedText = null;
            }
            dimension = this.z.getResources().getDimension(z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_14dp);
            LinearLayout linearLayout = this.z;
            if (z) {
                resources = linearLayout.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
            } else {
                resources = linearLayout.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            dimension2 = resources.getDimension(i2);
            if (stylizedText != null) {
                normalTextColour = stylizedText.getNormalTextColour();
                String endImageId = stylizedText.getEndImageId();
                body = stylizedText.getBody();
                str2 = endImageId;
                j3 = 0;
            } else {
                j3 = 0;
                str2 = null;
                body = null;
                normalTextColour = null;
            }
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j3 = 0;
            iQ = 0;
            str = null;
            str2 = null;
            body = null;
            c1Var = null;
            normalTextColour = null;
            dimension2 = 0.0f;
        }
        if ((j2 & 3) != j3) {
            com.google.android.play.core.splitinstall.l.K(this.w, str, BucketKey$BucketKeyValue.MODERATE_LOW);
            kotlin.jvm.internal.m.j0(this.z, dimension2);
            kotlin.jvm.internal.m.e0(this.z, dimension);
            com.facebook.appevents.c.o0(this.z, c1Var);
            DlsTextView dlsTextView = this.x;
            dlsTextView.getClass();
            try {
                kotlin.k kVar = Result.b;
                if (normalTextColour == null) {
                    normalTextColour = "#000000";
                }
                dlsTextView.setTextColor(in.swiggy.android.widget.grid.rxcards.view.di.b.Z(normalTextColour, 0));
                failure = Unit.f87273a;
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                LogInstrumentation.d("obd_bindingadapter_tag", "Error failed - " + thA.getMessage());
            }
            DlsTextView dlsTextView2 = this.x;
            dlsTextView2.getClass();
            in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
            if (body == null) {
                body = "";
            }
            eVar.i(body);
            Context context = dlsTextView2.getContext();
            context.getClass();
            dlsTextView2.setText(eVar.a(context));
            if (str2 != null && !StringsKt.T(str2)) {
                com.bumptech.glide.l lVarT = com.bumptech.glide.c.d(dlsTextView2.getContext()).t(str2);
                lVarT.Q(new in.swiggy.android.discovery.shimmercomms.c(1, eVar, dlsTextView2), null, lVarT, com.bumptech.glide.util.f.f15609a);
            }
            if (androidx.databinding.z.p >= 21) {
                this.z.setBackgroundTintList(ColorStateList.valueOf(iQ));
            }
        }
        if ((j2 & 2) != j3) {
            LinearLayout linearLayout2 = this.z;
            linearLayout2.getClass();
            linearLayout2.setClipToOutline(true);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
