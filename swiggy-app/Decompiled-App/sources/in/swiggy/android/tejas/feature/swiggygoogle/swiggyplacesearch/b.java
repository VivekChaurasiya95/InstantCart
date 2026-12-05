package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch;

import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @Deprecated
    @NotNull
    public static final String CLIENT_ID = "client-id";

    @NotNull
    private static final a Companion = new a(0);

    @Deprecated
    @NotNull
    public static final String LATITUDE = "latitude";

    @Deprecated
    @NotNull
    public static final String LONGITUDE = "longitude";

    @NotNull
    private final ISwiggyPlacesSearchAPI swiggyPlacesSearchAPI;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformerSwiggy;

    public b(ISwiggyPlacesSearchAPI iSwiggyPlacesSearchAPI, e eVar) {
        this.swiggyPlacesSearchAPI = iSwiggyPlacesSearchAPI;
        this.transformerSwiggy = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(String str, Double d2, Double d3, String str2, String str3, ContinuationImpl continuationImpl) {
        SwiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1 swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1;
        if (continuationImpl instanceof SwiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1) {
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1 = (SwiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1) continuationImpl;
            int i2 = swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1 = new SwiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1(this, continuationImpl);
            }
        } else {
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1 = new SwiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1(this, continuationImpl);
        }
        Object googlePlacesFromSwiggyPlaceAutoCompleteApiV2 = swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.label;
        if (i3 == 0) {
            l.b(googlePlacesFromSwiggyPlaceAutoCompleteApiV2);
            String str4 = d2 + "," + d3;
            Map<String, String> mapG = p0.g(new Pair(LATITUDE, String.valueOf(d2)), new Pair(LONGITUDE, String.valueOf(d3)), new Pair(CLIENT_ID, str3));
            ISwiggyPlacesSearchAPI iSwiggyPlacesSearchAPI = this.swiggyPlacesSearchAPI;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$0 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$1 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$2 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$3 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$4 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$5 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.L$6 = null;
            swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1.label = 1;
            googlePlacesFromSwiggyPlaceAutoCompleteApiV2 = iSwiggyPlacesSearchAPI.getGooglePlacesFromSwiggyPlaceAutoCompleteApiV2(str, str4, str2, mapG, swiggyGooglePlacesSearchManager$getPlacesFromPlaceAutoCompleteApiV2$1);
            if (googlePlacesFromSwiggyPlaceAutoCompleteApiV2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(googlePlacesFromSwiggyPlaceAutoCompleteApiV2);
        }
        Response response = (Response) googlePlacesFromSwiggyPlaceAutoCompleteApiV2;
        if (!response.isSuccessful()) {
            return new ArrayList();
        }
        h hVar = (h) response.body();
        if (hVar != null) {
            h hVar2 = (h) response.body();
            ArrayList arrayListC = hVar.c(hVar2 != null ? hVar2.getData() : null);
            if (arrayListC != null) {
                return new ArrayList(arrayListC);
            }
        }
        return new ArrayList();
    }
}
