package in.swiggy.android.tejas.im.feature.listing.model;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.tejas.im.feature.model.cartdata.BillDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartBill;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.BxGyOfferComm;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.CroutonComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMetadata;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartVariation;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66152a;

    public /* synthetic */ a(int i2) {
        this.f66152a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f66152a) {
            case 0:
                return MartMenuVariation._childSerializers$_anonymous_$1();
            case 1:
                return BillDetails._childSerializers$_anonymous_();
            case 2:
                return GetIMCartData._childSerializers$_anonymous_();
            case 3:
                return GetIMCartData._childSerializers$_anonymous_$0();
            case 4:
                return GetIMCartData._childSerializers$_anonymous_$1();
            case 5:
                return GetIMCartData._childSerializers$_anonymous_$2();
            case 6:
                return GetIMCartData._childSerializers$_anonymous_$3();
            case 7:
                return GetIMCartData._childSerializers$_anonymous_$4();
            case 8:
                return InstamartBill._childSerializers$_anonymous_();
            case 9:
                return InstamartStoresInfo._childSerializers$_anonymous_();
            case 10:
                return InstamartStoresInfo._childSerializers$_anonymous_$0();
            case 11:
                return BxGyOfferComm._childSerializers$_anonymous_();
            case 12:
                return Comms._childSerializers$_anonymous_();
            case 13:
                return Comms._childSerializers$_anonymous_$0();
            case 14:
                return Comms._childSerializers$_anonymous_$1();
            case 15:
                return Comms._childSerializers$_anonymous_$2();
            case 16:
                return Comms._childSerializers$_anonymous_$3();
            case 17:
                return CroutonComms._childSerializers$_anonymous_();
            case 18:
                return CroutonComms._childSerializers$_anonymous_$0();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return InstamartItem._childSerializers$_anonymous_();
            case 20:
                return InstamartItemMetadata._childSerializers$_anonymous_();
            case 21:
                return InstamartItemVariation._childSerializers$_anonymous_();
            case 22:
                return InstamartItemVariation._childSerializers$_anonymous_$0();
            case 23:
                return InstamartItemVariation._childSerializers$_anonymous_$1();
            case 24:
                return InstamartItemVariation._childSerializers$_anonymous_$2();
            case 25:
                return InstamartItemVariation._childSerializers$_anonymous_$3();
            case 26:
                return InstamartItemVariation._childSerializers$_anonymous_$4();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return InstamartItemVariation._childSerializers$_anonymous_$5();
            case 28:
                return LocalInstamartVariation._childSerializers$_anonymous_();
            default:
                return LocalInstamartVariation._childSerializers$_anonymous_$0();
        }
    }
}
