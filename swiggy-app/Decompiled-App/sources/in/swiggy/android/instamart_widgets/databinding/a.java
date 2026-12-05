package in.swiggy.android.instamart_widgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public static final SparseIntArray C;
    public final in.swiggy.android.imshoppinglist.shoppingListV2.popup.g A;
    public long B;
    public final ImageCard w;
    public final DlsTextView x;
    public in.swiggy.android.instamart_widgets.pdp.actioncard.b y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.chevron_container, 3);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.chevron_right_1, 4);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.chevron_right_2, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        ImageCard imageCard = (ImageCard) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = imageCard;
        this.x = dlsTextView;
        this.B = -1L;
        imageCard.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        this.A = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, 6);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.instamart_widgets.pdp.actioncard.b) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public final Unit a() {
        String link;
        in.swiggy.android.instamart_widgets.pdp.actioncard.b bVar = this.y;
        if (bVar == null) {
            return null;
        }
        bVar.onClick();
        in.swiggy.android.listingkit.interfaces.k kVar = bVar.n;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        CTA cta = bVar.f54745g.getCta();
        if (cta == null || (link = cta.getLink()) == null) {
            link = "";
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", link, null, 4);
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        String str2;
        int i2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.actioncard.b bVar = this.y;
        long j4 = 15 & j2;
        int i3 = 0;
        boolean zBooleanValue = false;
        i3 = 0;
        String str3 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 14) != 0) {
                if (bVar != null) {
                    aVar = bVar.f54748j;
                    if (aVar == null) {
                        Intrinsics.l("iconImageUrlBuilder");
                        throw null;
                    }
                    observableField = bVar.f54746h;
                } else {
                    observableField = null;
                    aVar = null;
                }
                R(1, observableField);
                str2 = observableField != null ? (String) observableField.e() : null;
            } else {
                j3 = 0;
                str2 = null;
                aVar = null;
            }
            if ((j2 & 13) != j3) {
                ObservableField observableField2 = bVar != null ? bVar.f54747i : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                }
            }
            long j5 = j2 & 12;
            if (j5 != j3) {
                if (bVar != null) {
                    int iIntValue = ((Number) bVar.p.getF87262a()).intValue();
                    zBooleanValue = ((Boolean) bVar.o.getF87262a()).booleanValue();
                    i2 = iIntValue;
                } else {
                    i2 = 0;
                }
                if (j5 != j3) {
                    j2 |= zBooleanValue ? 32L : 16L;
                }
                dimension = this.z.getResources().getDimension(zBooleanValue ? in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp);
                i3 = i2;
            }
            str = str3;
            str3 = str2;
        } else {
            j3 = 0;
            str = null;
            aVar = null;
        }
        if ((j2 & 14) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.f(this.w, str3, aVar, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 12) != j3) {
            kotlin.jvm.internal.m.X(this.z, i3);
            in.swiggy.android.network.interceptors.v.F(this.z, dimension);
        }
        if ((j2 & 8) != j3) {
            com.facebook.appevents.c.o0(this.z, this.A);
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
            this.B = 8L;
        }
        C();
    }
}
