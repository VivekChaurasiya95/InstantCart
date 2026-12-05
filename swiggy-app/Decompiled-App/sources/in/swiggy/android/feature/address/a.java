package in.swiggy.android.feature.address;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.ondevicellm.food.f;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.payment.model.juspay.response.JuspayInAppUPIGstResponse;
import in.swiggy.android.track.v4.data.trackactions.e;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0;
import in.swiggy.dls.im.componentkit.items.t0;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47622a;

    public /* synthetic */ a(int i2) {
        this.f47622a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z = false;
        switch (this.f47622a) {
            case 0:
                Float fValueOf = Float.valueOf(100.0f);
                Float f2 = ((in.swiggy.koordinates.core.a) obj).f85042c;
                if (f2 == null) {
                    f2 = fValueOf;
                }
                Float f3 = ((in.swiggy.koordinates.core.a) obj2).f85042c;
                if (f3 != null) {
                    fValueOf = f3;
                }
                return f2.compareTo(fValueOf);
            case 1:
                return Long.valueOf(((in.swiggy.android.feature.diagnostics.filestorage.items.a) obj2).j4()).compareTo(Long.valueOf(((in.swiggy.android.feature.diagnostics.filestorage.items.a) obj).j4()));
            case 2:
                JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount.JuspayInAppUPIAccountDetails account = ((JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount) obj).getAccount();
                String referenceId = account != null ? account.getReferenceId() : null;
                JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount.JuspayInAppUPIAccountDetails account2 = ((JuspayInAppUPIGstResponse.Payload.JuspayInAppUPIAccount) obj2).getAccount();
                return kotlin.comparisons.a.b(referenceId, account2 != null ? account2.getReferenceId() : null);
            case 3:
                return Long.valueOf(((in.swiggy.android.mrocrouton.a) obj).f57483h).compareTo(Long.valueOf(((in.swiggy.android.mrocrouton.a) obj2).f57483h));
            case 4:
                return kotlin.comparisons.a.b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 5:
                return kotlin.comparisons.a.b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 6:
                return kotlin.comparisons.a.b(((in.swiggy.android.nux.onboarding.a) obj).f60867a.b, ((in.swiggy.android.nux.onboarding.a) obj2).f60867a.b);
            case 7:
                Integer num = ((f) obj).f61136h;
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                Integer num2 = ((f) obj2).f61136h;
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
            case 8:
                return kotlin.comparisons.a.b((Double) ((Map.Entry) obj2).getValue(), (Double) ((Map.Entry) obj).getValue());
            case 9:
                return kotlin.comparisons.a.b((Double) ((Map.Entry) obj2).getValue(), (Double) ((Map.Entry) obj).getValue());
            case 10:
                String strN0 = StringsKt.n0((String) obj, '=');
                Locale locale = Locale.ROOT;
                String lowerCase = strN0.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = StringsKt.n0((String) obj2, '=').toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 11:
                DocumentUploadStatus.Status status = ((DocumentUploadStatus) obj).b;
                DocumentUploadStatus.Status status2 = DocumentUploadStatus.Status.ERROR;
                return Boolean.valueOf(status != status2).compareTo(Boolean.valueOf(((DocumentUploadStatus) obj2).b != status2));
            case 12:
                String str = ((in.swiggy.android.composer.feature.referral.data.b) obj).f38145a;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((in.swiggy.android.composer.feature.referral.data.b) obj2).f38145a.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 13:
                return Boolean.valueOf(!((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj).f37793c).compareTo(Boolean.valueOf(!((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj2).f37793c));
            case 14:
                return Boolean.valueOf(!((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj).f37793c).compareTo(Boolean.valueOf(!((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj2).f37793c));
            case 15:
                return Integer.valueOf(((in.swiggy.android.track.v4.repository.local.b) obj).c()).compareTo(Integer.valueOf(((in.swiggy.android.track.v4.repository.local.b) obj2).c()));
            case 16:
                Integer intOrNull = StringsKt.toIntOrNull(((e) obj).f66715a);
                Integer numValueOf2 = Integer.valueOf(intOrNull != null ? intOrNull.intValue() : Integer.MAX_VALUE);
                Integer intOrNull2 = StringsKt.toIntOrNull(((e) obj2).f66715a);
                return numValueOf2.compareTo(Integer.valueOf(intOrNull2 != null ? intOrNull2.intValue() : Integer.MAX_VALUE));
            case 17:
                e eVar = (e) obj2;
                Boolean boolValueOf = Boolean.valueOf(eVar.f66721h != null && eVar.f66718e);
                e eVar2 = (e) obj;
                if (eVar2.f66721h != null && eVar2.f66718e) {
                    z = true;
                }
                return boolValueOf.compareTo(Boolean.valueOf(z));
            case 18:
                return Long.valueOf(((MroCartEntry) obj2).getCreatedAt()).compareTo(Long.valueOf(((MroCartEntry) obj).getCreatedAt()));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Boolean.valueOf(((b0) obj2).f72628c).compareTo(Boolean.valueOf(((b0) obj).f72628c));
            case 20:
                return Integer.valueOf(((String) obj).length()).compareTo(Integer.valueOf(((String) obj2).length()));
            case 21:
                return Integer.valueOf(((String) obj).length()).compareTo(Integer.valueOf(((String) obj2).length()));
            case 22:
                return kotlin.comparisons.a.b((Integer) ((Pair) obj).f87263a, (Integer) ((Pair) obj2).f87263a);
            case 23:
                return Integer.valueOf(((t0) obj).f84050a.length()).compareTo(Integer.valueOf(((t0) obj2).f84050a.length()));
            case 24:
                return Integer.valueOf(((t0) obj).f84050a.length()).compareTo(Integer.valueOf(((t0) obj2).f84050a.length()));
            case 25:
                return Integer.valueOf(((String) obj).length()).compareTo(Integer.valueOf(((String) obj2).length()));
            case 26:
                return Integer.valueOf(((in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e) ((Pair) obj).f87263a).f84769a).compareTo(Integer.valueOf(((in.swiggy.kmm.asseturlbuilder.v2.transformer.utils.e) ((Pair) obj2).f87263a).f84769a));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Float f4 = ((in.swiggy.koordinates.core.a) obj).f85042c;
                Float fValueOf2 = Float.valueOf(f4 != null ? f4.floatValue() : 100.0f);
                Float f5 = ((in.swiggy.koordinates.core.a) obj2).f85042c;
                return fValueOf2.compareTo(Float.valueOf(f5 != null ? f5.floatValue() : 100.0f));
            case 28:
                Float f6 = ((in.swiggy.koordinates.core.a) obj).f85042c;
                Float fValueOf3 = Float.valueOf(f6 != null ? f6.floatValue() : 100.0f);
                Float f7 = ((in.swiggy.koordinates.core.a) obj2).f85042c;
                return fValueOf3.compareTo(Float.valueOf(f7 != null ? f7.floatValue() : 100.0f));
            default:
                Float f8 = ((in.swiggy.koordinates.core.a) obj).f85042c;
                Float fValueOf4 = Float.valueOf(f8 != null ? f8.floatValue() : 100.0f);
                Float f9 = ((in.swiggy.koordinates.core.a) obj2).f85042c;
                return fValueOf4.compareTo(Float.valueOf(f9 != null ? f9.floatValue() : 100.0f));
        }
    }
}
