package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.widget_item_dinersone_restaurant.q;
import in.swiggy.android.widget_item_dinersone_restaurant.w;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.ImageChicletCard;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.PromotedPosition;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends z {
    public static final SparseIntArray D;
    public q A;
    public f B;
    public long C;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final ImageChicletCard y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(w.subtext_container, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageChicletCard imageChicletCard = (ImageChicletCard) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = imageChicletCard;
        this.z = dlsTextView2;
        this.C = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        imageChicletCard.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((q) obj);
        return true;
    }

    public final void Z(q qVar) {
        this.A = qVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        boolean z;
        boolean z2;
        int iIntValue;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar;
        String str;
        String str2;
        f fVar;
        String str3;
        String str4;
        int iIntValue2;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar2;
        String url;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVar;
        LocalOfferPresentationV2 vendorOffer;
        String title;
        LocalOfferPresentationV2 vendorOffer2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        q qVar = this.A;
        int i2 = 0;
        z = false;
        boolean z3 = false;
        String str5 = null;
        if ((31 & j2) != 0) {
            j4 = 0;
            if ((j2 & 24) == 0 || qVar == null) {
                j3 = j2;
                j5 = 24;
                j6 = 28;
                j7 = 26;
                j8 = 25;
                iIntValue = 0;
                iIntValue2 = 0;
                str2 = null;
                fVar = null;
                str3 = null;
                str4 = null;
                eVar2 = null;
            } else {
                str2 = qVar.T;
                fVar = this.B;
                if (fVar == null) {
                    fVar = new f(0);
                    this.B = fVar;
                }
                fVar.b = qVar;
                j6 = 28;
                str3 = qVar.G;
                iIntValue = ((Number) qVar.Q.getF87262a()).intValue();
                j7 = 26;
                iIntValue2 = ((Number) qVar.R.getF87262a()).intValue();
                str4 = (String) qVar.I.getF87262a();
                j8 = 25;
                j5 = 24;
                DinersoneRestaurantEntity dinersoneRestaurantEntity = qVar.N;
                Media media = (Media) CollectionsKt.firstOrNull(dinersoneRestaurantEntity.getData().getMediaFiles());
                if (media == null || (url = media.getUrl()) == null) {
                    url = "";
                }
                try {
                    if (StringsKt.K(url, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                        j3 = j2;
                        try {
                            url = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(url, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                        } catch (Exception unused) {
                        }
                    } else {
                        j3 = j2;
                    }
                } catch (Exception unused2) {
                }
                in.swiggy.dls.componentkit.nuggets.a aVar = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(url, in.swiggy.android.commonsui.utils.dls.j.a(qVar.P0(), BusinessLine.Dineout, Integer.valueOf(((Number) qVar.Q.getF87262a()).intValue()), Integer.valueOf(((Number) qVar.R.getF87262a()).intValue()), false, false, 992), in.swiggy.android.commonsui.utils.dls.i.c(qVar.M0(), 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25)));
                if (dinersoneRestaurantEntity.getData().getOfferInfoV3() == null) {
                    cVar = null;
                } else {
                    LocalOfferInfoV3 offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
                    if (((offerInfoV3 == null || (vendorOffer2 = offerInfoV3.getVendorOffer()) == null) ? null : vendorOffer2.getTitle()) != null) {
                        LocalOfferInfoV3 offerInfoV4 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
                        cVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c((offerInfoV4 == null || (vendorOffer = offerInfoV4.getVendorOffer()) == null || (title = vendorOffer.getTitle()) == null) ? "" : title, null, "", null, null, 24);
                    } else {
                        cVar = null;
                    }
                }
                eVar2 = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar, null, cVar, Boolean.FALSE, null, dinersoneRestaurantEntity.getData().getPromoted(), in.swiggy.dls.componentkit.nuggets.imagechicletcard.b.f81211e, qVar.L, false, o0.b(new Pair(XPKeys.ASYNCVIEWSTUB_ENABLED, (String) qVar.S.getF87262a())), false, PromotedPosition.TOP, null, 23040);
                qVar.Q0().a();
                ObservableBoolean observableBoolean = qVar.V;
                String strV0 = qVar.V0();
                if (strV0 != null) {
                    qVar.U.f(strV0);
                    observableBoolean.f(true);
                } else {
                    observableBoolean.f(false);
                }
            }
            if ((j3 & j8) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = qVar != null ? qVar.V : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j3 & j7) != 0) {
                ObservableBoolean observableBoolean3 = qVar != null ? qVar.E : null;
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                }
            }
            if ((j3 & j6) != 0) {
                ObservableField observableField = qVar != null ? qVar.U : null;
                R(2, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                }
            }
            z = z3;
            str = str5;
            eVar = eVar2;
            i2 = iIntValue2;
        } else {
            j3 = j2;
            j4 = 0;
            j5 = 24;
            j6 = 28;
            j7 = 26;
            j8 = 25;
            z = false;
            z2 = false;
            iIntValue = 0;
            eVar = null;
            str = null;
            str2 = null;
            fVar = null;
            str3 = null;
            str4 = null;
        }
        if ((j3 & j5) != j4) {
            com.bumptech.glide.d.y0(this.w, str2);
            com.facebook.appevents.c.o0(this.x, fVar);
            com.facebook.appevents.c.W(this.x, str4, null, null, null, null);
            com.facebook.appevents.c.k0(this.y, i2);
            com.facebook.appevents.c.l0(this.y, iIntValue);
            this.y.setDataModel(eVar);
            if (z.p >= 4) {
                this.x.setContentDescription(str3);
            }
        }
        if ((j3 & j7) != j4) {
            this.y.setFavorite(z);
        }
        if ((j3 & j6) != j4) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j3 & j8) != j4) {
            com.facebook.appevents.c.z0(this.z, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        C();
    }
}
