package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k A;
    public long B;
    public final ConstraintLayout w;
    public final ShapeableImageView x;
    public final ShapeableImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.explore_more_image_stack, 4);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.explore_more_arrow_container, 5);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.explore_more_arrow, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[2];
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = constraintLayout;
        this.x = shapeableImageView;
        this.y = shapeableImageView2;
        this.z = dlsTextView;
        this.B = -1L;
        constraintLayout.setTag(null);
        shapeableImageView.setTag(null);
        shapeableImageView2.setTag(null);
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
        this.A = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.k kVar = this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || kVar == null) {
            str = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            i2 = kVar.f46939f;
            str = kVar.f46943j;
            str2 = kVar.f46944k;
            i3 = kVar.f46940g;
            i4 = kVar.f46941h;
            i5 = kVar.f46942i;
            str3 = kVar.f46945l;
        }
        if (j3 != 0) {
            ConstraintLayout constraintLayout = this.w;
            constraintLayout.getClass();
            constraintLayout.setOnClickListener(kVar != null ? new com.google.android.exoplayer2.ui.b0(kVar, 27) : null);
            ConstraintLayout constraintLayout2 = this.w;
            constraintLayout2.getClass();
            if (kVar == null) {
                i6 = 4;
            } else {
                String str4 = kVar.p;
                float f2 = kVar.q;
                GradientDrawable gradientDrawable = new GradientDrawable();
                i6 = 4;
                Context context = constraintLayout2.getContext();
                context.getClass();
                gradientDrawable.setColor(in.swiggy.android.dlsutils.a.d(context, kVar.f46946m, 0, null));
                CornerRadius cornerRadius = kVar.o;
                Context context2 = constraintLayout2.getContext();
                float fC = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopLeft(), context2);
                float fC2 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getTopRight(), context2);
                float fC3 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomRight(), context2);
                float fC4 = androidx.compose.ui.contentcapture.b.c(cornerRadius.getBottomLeft(), context2);
                gradientDrawable.setCornerRadii(new float[]{fC, fC, fC2, fC2, fC3, fC3, fC4, fC4});
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !StringsKt.T(str4)) {
                    int iB = kotlin.math.c.b(androidx.compose.ui.contentcapture.b.c(f2, constraintLayout2.getContext()));
                    Context context3 = constraintLayout2.getContext();
                    context3.getClass();
                    gradientDrawable.setStroke(iB, androidx.core.graphics.b.e(in.swiggy.android.dlsutils.a.d(context3, str4, 0, null), kotlin.ranges.r.d(kotlin.math.c.b(kVar.r * 255.0f), 0, 255)));
                }
                constraintLayout2.setBackground(gradientDrawable);
                Padding padding = kVar.n;
                constraintLayout2.setPadding(kotlin.math.c.b(androidx.compose.ui.contentcapture.b.c(padding.getLeft(), constraintLayout2.getContext())), kotlin.math.c.b(androidx.compose.ui.contentcapture.b.c(padding.getTop(), constraintLayout2.getContext())), kotlin.math.c.b(androidx.compose.ui.contentcapture.b.c(padding.getRight(), constraintLayout2.getContext())), kotlin.math.c.b(androidx.compose.ui.contentcapture.b.c(padding.getBottom(), constraintLayout2.getContext())));
            }
            com.facebook.appevents.c.k0(this.w, i2);
            com.facebook.appevents.c.l0(this.w, i3);
            in.swiggy.android.widgetlist.menufooter.di.a.i(this.x, kVar);
            com.facebook.appevents.c.k0(this.x, i5);
            com.facebook.appevents.c.l0(this.x, i4);
            ShapeableImageView shapeableImageView = this.x;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
            com.google.android.play.core.splitinstall.l.K(shapeableImageView, str, bucketKey$BucketKeyValue);
            in.swiggy.android.widgetlist.menufooter.di.a.i(this.y, kVar);
            com.facebook.appevents.c.k0(this.y, i5);
            com.facebook.appevents.c.l0(this.y, i4);
            com.google.android.play.core.splitinstall.l.K(this.y, str2, bucketKey$BucketKeyValue);
            String str5 = str3;
            com.bumptech.glide.d.y0(this.z, str5);
            if (androidx.databinding.z.p >= i6) {
                this.x.setContentDescription(str5);
            }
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
