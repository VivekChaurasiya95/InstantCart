package in.swiggy.android.tejas.feature.tracking;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.semantics.b0;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.swiggy.android.commonsui.ui.view.f;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66151a;

    public /* synthetic */ a(int i2) {
        this.f66151a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.f66151a) {
            case 0:
                Response response = (Response) obj;
                response.getClass();
                return Boolean.valueOf(response.isSuccessful());
            case 1:
                Response response2 = (Response) obj;
                response2.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) response2.body();
            case 2:
                Response response3 = (Response) obj;
                response3.getClass();
                return Boolean.valueOf(response3.isSuccessful());
            case 3:
                Response response4 = (Response) obj;
                response4.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) response4.body();
            case 4:
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                aVar.getClass();
                Integer statusCode = aVar.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                String str = (String) obj;
                in.swiggy.android.tejas.network.proto.b bVar = in.swiggy.android.tejas.network.proto.b.INSTANCE;
                str.getClass();
                return com.airbnb.lottie.compose.a.m("\"tintColor\"", com.airbnb.lottie.compose.a.m("\"tintColour\"", com.airbnb.lottie.compose.a.m("\"imageID\"", new Regex("\"imageId\"").replace(str, "\"id\""), "\"id\""), "\"color\""), "\"color\"");
            case 6:
                String str2 = (String) obj;
                in.swiggy.android.tejas.network.proto.b bVar2 = in.swiggy.android.tejas.network.proto.b.INSTANCE;
                str2.getClass();
                in.swiggy.android.tejas.network.proto.b.INSTANCE.getClass();
                StringBuilder sb = new StringBuilder(str2.length());
                int length = 0;
                while (length < str2.length()) {
                    int iR = StringsKt.R(str2, "\"secondaryInfo\"", length, false, 4);
                    if (iR == -1) {
                        sb.append((CharSequence) str2, length, str2.length());
                    } else {
                        sb.append((CharSequence) str2, length, iR);
                        int iD = in.swiggy.android.tejas.network.proto.b.d(iR, str2, "\"secondaryInfo\"");
                        if (iD >= str2.length()) {
                            sb.append((CharSequence) str2, iR, str2.length());
                        } else {
                            char cCharAt = str2.charAt(iD);
                            if (cCharAt == '[') {
                                length = iD + 1;
                                sb.append((CharSequence) str2, iR, length);
                            } else if (cCharAt != '{') {
                                length = 15 + iR;
                                sb.append((CharSequence) str2, iR, length);
                            } else {
                                int iA = in.swiggy.android.tejas.network.proto.b.a(iD, str2);
                                if (iA == -1) {
                                    sb.append((CharSequence) str2, iR, str2.length());
                                    length = str2.length();
                                } else {
                                    sb.append((CharSequence) str2, iR, iD);
                                    sb.append('[');
                                    int i2 = iA + 1;
                                    sb.append((CharSequence) str2, iD, i2);
                                    sb.append(']');
                                    length = i2;
                                }
                            }
                        }
                    }
                    return sb.toString();
                }
                return sb.toString();
            case 7:
                MatchResult matchResult = (MatchResult) obj;
                in.swiggy.android.tejas.network.proto.b bVar3 = in.swiggy.android.tejas.network.proto.b.INSTANCE;
                matchResult.getClass();
                return w.D("\"", (String) matchResult.a().get(1), "\":-7001");
            case 8:
                int i3 = TrackOrderActivity.N;
                return Unit.f87273a;
            case 9:
                in.swiggy.android.mxn_common.helpers.b bVar4 = TrackAddressHalfCardFragment.A0;
                ((String) obj).getClass();
                return Unit.f87273a;
            case 10:
                in.swiggy.android.composer.feature.addressHalfCard.data.a aVar2 = (in.swiggy.android.composer.feature.addressHalfCard.data.a) obj;
                aVar2.getClass();
                return Boolean.valueOf(aVar2.f37794d);
            case 11:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 12:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 13:
                return Unit.f87273a;
            case 14:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 15:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 16:
                Drawable drawable = (Drawable) obj;
                drawable.getClass();
                return new f(drawable, 1);
            case 17:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 18:
                in.swiggy.android.tejas.feature.listing.grid.c cVar = (in.swiggy.android.tejas.feature.listing.grid.c) obj;
                ArrayList arrayList = in.swiggy.android.utils.b0.f67997a;
                cVar.getClass();
                String strC = cVar.c();
                int iD2 = cVar.d();
                int iA2 = cVar.a();
                float fE = cVar.e();
                float fB = cVar.b();
                int iD3 = 1 / cVar.d();
                StringBuilder sbR = androidx.activity.a.r(iD2, "Wrong Config for card ", strC, " \nwith row * Col [", " * ");
                sbR.append(iA2);
                sbR.append("] \nand width factor is ");
                sbR.append(fE);
                sbR.append(" \nand height factor value is ");
                sbR.append(fB);
                sbR.append(" \nPlease correct the factor value of width, as width factor cannot be less than ");
                sbR.append(iD3);
                sbR.append(" for this config.");
                arrayList.add(sbR.toString());
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Throwable th = (Throwable) obj;
                th.getClass();
                in.swiggy.android.commons.utils.w.l("DiscoveryFilterGroupInlineViewModel", th);
                return Unit.f87273a;
            case 20:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 21:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 22:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 23:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 24:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 25:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                in.swiggy.android.commons.utils.w.l("DiscoverySortInlineViewModel", th2);
                return Unit.f87273a;
            case 26:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 28:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                in.swiggy.android.commons.utils.w.l("ItemFacetViewModelV2", th3);
                return Unit.f87273a;
            default:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
        }
    }
}
