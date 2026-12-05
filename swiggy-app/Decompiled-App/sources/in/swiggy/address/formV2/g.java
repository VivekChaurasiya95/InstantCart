package in.swiggy.address.formV2;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.work.impl.model.p;
import in.swiggy.address.formV2.data.ImageSourceType;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.addresskit.models.EntryType;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27854a;
    public final /* synthetic */ AddressFormActivityV2 b;

    public /* synthetic */ g(AddressFormActivityV2 addressFormActivityV2, int i2) {
        this.f27854a = i2;
        this.b = addressFormActivityV2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Intent intent;
        int i2 = this.f27854a;
        AddressFormActivityV2 addressFormActivityV2 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.address.formV2.data.h hVar = (in.swiggy.address.formV2.data.h) obj;
                if (!(hVar instanceof in.swiggy.address.formV2.data.d)) {
                    if (hVar instanceof in.swiggy.address.formV2.data.e) {
                        Intent intent2 = new Intent();
                        in.swiggy.address.formV2.data.e eVar = (in.swiggy.address.formV2.data.e) hVar;
                        intent2.putExtra(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, eVar.f27844a);
                        intent2.putExtra("addressJson", eVar.b);
                        addressFormActivityV2.setResult(-1, intent2);
                        MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
                        MovieBeamLoginContextManager$State movieBeamLoginContextManager$State2 = MovieBeamLoginContextManager$State.ADDRESS_FORM_ACTIVE;
                        if (movieBeamLoginContextManager$State == movieBeamLoginContextManager$State2 && in.swiggy.android.moviebeam.context.b.f57473a == movieBeamLoginContextManager$State2) {
                            in.swiggy.android.moviebeam.context.b.f57476e = true;
                            in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.ADDRESS_SAVED);
                        }
                        addressFormActivityV2.finish();
                    } else if (hVar instanceof in.swiggy.address.formV2.data.g) {
                        in.swiggy.address.formV2.data.g gVar = (in.swiggy.address.formV2.data.g) hVar;
                        boolean z = gVar.f27846a;
                        boolean z2 = gVar.b;
                        int i3 = AddressFormActivityV2.G;
                        try {
                            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.parse("package:" + addressFormActivityV2.getPackageName()));
                        } catch (ActivityNotFoundException unused) {
                            intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                        }
                        if (z) {
                            addressFormActivityV2.x.a(intent);
                        } else if (z2) {
                            addressFormActivityV2.y.a(intent);
                        } else {
                            addressFormActivityV2.F.a(intent);
                        }
                    } else {
                        if (!(hVar instanceof in.swiggy.address.formV2.data.f)) {
                            p.j();
                            return null;
                        }
                        if (addressFormActivityV2.n == null) {
                            Intrinsics.l("addressFlowNavigator");
                            throw null;
                        }
                        androidx.activity.result.b bVar = addressFormActivityV2.A;
                        String addressJson = ((AddressFormConfig) addressFormActivityV2.C0().getValue()).getAddressJson();
                        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = ((AddressFormConfig) addressFormActivityV2.C0().getValue()).getSearchedLocationUiDataConfiguration();
                        BusinessLine businessLine = ((AddressFormConfig) addressFormActivityV2.C0().getValue()).getBusinessLine();
                        String uuid = ((AddressFormConfig) addressFormActivityV2.C0().getValue()).getUuid();
                        bVar.getClass();
                        addressJson.getClass();
                        businessLine.getClass();
                        uuid.getClass();
                        AddressPageMetaData addressPageMetaData = new AddressPageMetaData("address-form-page", null, addressJson, null, searchedLocationUiDataConfiguration, null, EntryType.MODIFY_ADDRESS, uuid);
                        Intent intent3 = new Intent(addressFormActivityV2, (Class<?>) AddressActivityV5.class);
                        intent3.putExtra("ADDRESS_PAGE_META_DATA", addressPageMetaData);
                        intent3.putExtra("extra_business_line", businessLine);
                        bVar.a(intent3);
                    }
                    break;
                } else {
                    MovieBeamLoginContextManager$State movieBeamLoginContextManager$State3 = in.swiggy.android.moviebeam.context.b.f57473a;
                    MovieBeamLoginContextManager$State movieBeamLoginContextManager$State4 = MovieBeamLoginContextManager$State.ADDRESS_FORM_ACTIVE;
                    if (movieBeamLoginContextManager$State3 == movieBeamLoginContextManager$State4 && in.swiggy.android.moviebeam.context.b.f57473a == movieBeamLoginContextManager$State4) {
                        in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
                    }
                    addressFormActivityV2.finish();
                }
                return Unit.f87273a;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    addressFormActivityV2.r.f62154d.invoke();
                }
                return Unit.f87273a;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    addressFormActivityV2.s.f62154d.invoke();
                }
                return Unit.f87273a;
            default:
                int i4 = h.f27855a[((ImageSourceType) obj).ordinal()];
                if (i4 == 1) {
                    addressFormActivityV2.t.f62154d.invoke();
                } else {
                    if (i4 != 2) {
                        p.j();
                        return null;
                    }
                    int i5 = AddressFormActivityV2.G;
                    int iD = r.d(3 - ((List) addressFormActivityV2.D0().L3().b.f87960a.getValue()).size(), 1, 3);
                    if (iD == 1) {
                        addressFormActivityV2.C.a(com.payu.otpparser.d.p());
                    } else if (iD != 2) {
                        addressFormActivityV2.E.a(com.payu.otpparser.d.p());
                    } else {
                        addressFormActivityV2.D.a(com.payu.otpparser.d.p());
                    }
                }
                return Unit.f87273a;
        }
    }
}
