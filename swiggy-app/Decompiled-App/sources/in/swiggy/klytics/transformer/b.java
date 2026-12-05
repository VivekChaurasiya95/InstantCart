package in.swiggy.klytics.transformer;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.klytics.swiggylytics.m;
import in.swiggy.koordinates.compass.directions.api.models.swiggy.g;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.PlaceType;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.k;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.n;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.q;
import in.swiggy.localsearch.text.synonyms.SynonymsData;
import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.s;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84680a;

    public /* synthetic */ b(int i2) {
        this.f84680a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f84680a) {
            case 0:
                return (kotlinx.serialization.json.b) in.swiggy.klytics.utils.a.f84687a.getF87262a();
            case 1:
                return in.swiggy.klytics.utils.b.f84688a;
            case 2:
                return m.f84677a;
            case 3:
                d dVar = d.f84684a;
                return in.swiggy.klytics.singleton.a.f84652a;
            case 4:
                return s.a(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(8));
            case 5:
                return s.a(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(9));
            case 6:
                return new e(in.swiggy.koordinates.compass.analytics.a.f84820a, 0);
            case 7:
                return new e(in.swiggy.koordinates.compass.directions.api.models.swiggy.a.f84901a, 0);
            case 8:
                return new e(g.f84905a, 0);
            case 9:
                return new e(in.swiggy.koordinates.compass.directions.dataSource.storage.b.f84929a, 0);
            case 10:
                return new e(in.swiggy.koordinates.compass.directions.dataSource.storage.e.f84931a, 0);
            case 11:
                return PlaceType._init_$_anonymous_();
            case 12:
                return new e(n.f85028a, 0);
            case 13:
                return new e(q.f85034a, 0);
            case 14:
                return new e(z1.f88597a, 0);
            case 15:
                return new e(k.f85023a, 0);
            case 16:
                return PlaceType.Companion.serializer();
            case 17:
                return new e(new e(z1.f88597a, 0), 0);
            case 18:
                return new e(e0.f88518a, 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return SynonymsData._childSerializers$_anonymous_();
            case 20:
                return SynonymsData._childSerializers$_anonymous_$0();
            case 21:
                return new io.ktor.util.e();
            case 22:
                return new OkHttpClient.Builder().build();
            case 23:
                return Unit.f87273a;
            case 24:
                return Unit.f87273a;
            case 25:
                return Unit.f87273a;
            case 26:
                return new ArrayList();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new ArrayList();
            case 28:
                WeekDay[] weekDayArrValues = WeekDay.values();
                weekDayArrValues.getClass();
                return new b0("io.ktor.util.date.WeekDay", weekDayArrValues);
            default:
                Month[] monthArrValues = Month.values();
                monthArrValues.getClass();
                return new b0("io.ktor.util.date.Month", monthArrValues);
        }
    }
}
