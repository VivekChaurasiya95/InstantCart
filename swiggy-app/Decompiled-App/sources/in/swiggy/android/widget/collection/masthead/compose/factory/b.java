package in.swiggy.android.widget.collection.masthead.compose.factory;

import androidx.work.impl.model.p;
import com.bumptech.glide.d;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.widget.collection.masthead.compose.kit.CollectionMastheadDisplayType;
import in.swiggy.android.widget.compose.kit.o;
import kotlin.text.w;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f69500a;

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    public b(in.swiggy.android.tejas.feature.restaurant.model.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        CollectionMastheadDisplayType collectionMastheadDisplayType;
        float fFloatValue;
        cVar.getClass();
        int i2 = a.f69499a[bVar.a().g().ordinal()];
        if (i2 == 1) {
            collectionMastheadDisplayType = CollectionMastheadDisplayType.ImageOnly;
        } else {
            if (i2 != 2) {
                p.j();
                throw null;
            }
            collectionMastheadDisplayType = CollectionMastheadDisplayType.ImageWithText;
        }
        CollectionMastheadDisplayType collectionMastheadDisplayType2 = collectionMastheadDisplayType;
        int i3 = a.b[collectionMastheadDisplayType2.ordinal()];
        if (i3 == 1) {
            fFloatValue = 1.0f;
        } else {
            if (i3 != 2) {
                p.j();
                throw null;
            }
            Float fG = w.g(bVar.a().a());
            if (fG == null) {
                fFloatValue = 3.44f;
            } else {
                Float f2 = fG.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fG : null;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 3.44f;
                }
            }
        }
        float f3 = fFloatValue;
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        int iB = kotlin.math.c.b(iD / f3);
        in.swiggy.android.tejas.feature.restaurant.model.c cVarA = bVar.a();
        this.f69500a = i.d(i.a(new in.swiggy.android.widget.collection.masthead.compose.kit.a(cVarA.d(), in.swiggy.android.commons.utils.contextservice.c.f(cVar, iB, iD, cVarA.b(), null, androidx.compose.ui.unit.a.q("bannerId", cVarA.d()), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE), d.Q(), cVarA.f(), cVarA.c(), f3, collectionMastheadDisplayType2)));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f69500a;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
    }
}
