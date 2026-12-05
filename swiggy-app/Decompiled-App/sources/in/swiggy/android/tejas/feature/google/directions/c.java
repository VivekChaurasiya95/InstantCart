package in.swiggy.android.tejas.feature.google.directions;

import android.util.Base64;
import com.google.android.gms.maps.model.LatLng;
import defpackage.w;
import in.swiggy.android.tejas.feature.google.directions.model.e;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.flowable.z;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String baseUrl;

    @NotNull
    private final IDirectionsAPI directionsApi;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c googleResponseTransformer;

    @NotNull
    private final IDirectionsSwiggyApi swiggyDirectionsApi;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyResponseTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.google.signers.b urlSigner;

    public c(String str, IDirectionsAPI iDirectionsAPI, IDirectionsSwiggyApi iDirectionsSwiggyApi, in.swiggy.android.tejas.feature.google.signers.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        str.getClass();
        iDirectionsAPI.getClass();
        iDirectionsSwiggyApi.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.baseUrl = str;
        this.directionsApi = iDirectionsAPI;
        this.swiggyDirectionsApi = iDirectionsSwiggyApi;
        this.urlSigner = aVar;
        this.googleResponseTransformer = cVar;
        this.swiggyResponseTransformer = cVar2;
    }

    public final io.reactivex.internal.operators.single.b a(LatLng latLng, LatLng latLng2, ArrayList arrayList, boolean z) throws NoSuchAlgorithmException, InvalidKeyException {
        double d2 = latLng.b;
        double d3 = latLng.f21233a;
        latLng2.getClass();
        double d4 = latLng2.b;
        double d5 = latLng2.f21233a;
        if (z) {
            IDirectionsSwiggyApi iDirectionsSwiggyApi = this.swiggyDirectionsApi;
            in.swiggy.android.tejas.feature.google.directionscache.api.a aVar = new in.swiggy.android.tejas.feature.google.directionscache.api.a(new in.swiggy.android.tejas.feature.google.directionscache.api.b(d3, d2));
            in.swiggy.android.tejas.feature.google.directionscache.api.a aVar2 = new in.swiggy.android.tejas.feature.google.directionscache.api.a(new in.swiggy.android.tejas.feature.google.directionscache.api.b(d5, d4));
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                LatLng latLng3 = (LatLng) arrayList.get(i2);
                latLng3.getClass();
                arrayList2.add(new in.swiggy.android.tejas.feature.google.directionscache.api.a(new in.swiggy.android.tejas.feature.google.directionscache.api.b(latLng3.f21233a, latLng3.b)));
            }
            io.reactivex.d<Response<e>> directions = iDirectionsSwiggyApi.getDirections(new in.swiggy.android.tejas.feature.google.directionscache.api.c(aVar, aVar2, arrayList2));
            b bVar = new b(3, new in.swiggy.android.tejas.feature.dishfirst.b(5));
            directions.getClass();
            k0 k0Var = new k0(new c0(new z(new c0(directions, bVar, 2), new b(4, new in.swiggy.android.tejas.feature.dishfirst.b(9))), new b(5, new in.swiggy.android.tejas.feature.dishfirst.b(10)), 2));
            final DirectionsManager$getDirections$5 directionsManager$getDirections$5 = new DirectionsManager$getDirections$5(1, this.swiggyResponseTransformer, in.swiggy.android.tejas.commons.transformers.c.class, "transform", "transform(Ljava/lang/Object;)Ljava/lang/Object;", 0);
            final int i3 = 0;
            return new io.reactivex.internal.operators.single.b(k0Var, new io.reactivex.functions.c() { // from class: in.swiggy.android.tejas.feature.google.directions.a
                @Override // io.reactivex.functions.c
                public final Object apply(Object obj) {
                    int i4 = i3;
                    Function1 function1 = directionsManager$getDirections$5;
                    switch (i4) {
                        case 0:
                            obj.getClass();
                            return (ArrayList) ((DirectionsManager$getDirections$5) function1).invoke(obj);
                        default:
                            obj.getClass();
                            return (ArrayList) ((DirectionsManager$getDirections$9) function1).invoke(obj);
                    }
                }
            }, 2);
        }
        IDirectionsAPI iDirectionsAPI = this.directionsApi;
        in.swiggy.android.tejas.feature.google.signers.b bVar2 = this.urlSigner;
        String str = this.baseUrl;
        ((in.swiggy.android.tejas.feature.google.signers.a) bVar2).getClass();
        str.getClass();
        String strConcat = (str + "/maps/api/directions/json" + String.format("?origin=%s&destination=%s&waypoints=via:%s&alternatives=true&region=in&avoid=tolls|highways|ferries", Arrays.copyOf(new Object[]{d3 + "," + d2, d5 + "," + d4, CollectionsKt.b0(arrayList, CLConstants.SALT_DELIMETER, null, null, new in.swiggy.android.tejas.feature.dishfirst.b(11), 30)}, 3))).concat("&client=gme-bundltechnologies");
        String strReplace = "EIe0LIaSQGsp7Etzz15yMtQLCKA=".replace('-', '+');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('_', IOUtils.DIR_SEPARATOR_UNIX);
        strReplace2.getClass();
        byte[] bArrDecode = Base64.decode(strReplace2, 2);
        URL url = new URL(strConcat);
        bArrDecode.getClass();
        String path = url.getPath();
        path.getClass();
        String query = url.getQuery();
        query.getClass();
        String strM = w.m(path, "?", query);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        byte[] bytes = strM.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(mac.doFinal(bytes), 2);
        strEncodeToString.getClass();
        String strReplace3 = strEncodeToString.replace('+', '-');
        strReplace3.getClass();
        String strReplace4 = strReplace3.replace(IOUtils.DIR_SEPARATOR_UNIX, '_');
        strReplace4.getClass();
        String strM2 = w.m(strM, "&signature=", strReplace4);
        io.reactivex.d<Response<in.swiggy.android.tejas.feature.google.directions.model.c>> directions2 = iDirectionsAPI.getDirections(url.getProtocol() + "://" + url.getHost() + strM2);
        b bVar3 = new b(0, new in.swiggy.android.tejas.feature.dishfirst.b(6));
        directions2.getClass();
        final int i4 = 1;
        k0 k0Var2 = new k0(new c0(new z(new c0(directions2, bVar3, 2), new b(1, new in.swiggy.android.tejas.feature.dishfirst.b(7))), new b(2, new in.swiggy.android.tejas.feature.dishfirst.b(8)), 2));
        final DirectionsManager$getDirections$9 directionsManager$getDirections$9 = new DirectionsManager$getDirections$9(1, this.googleResponseTransformer, in.swiggy.android.tejas.commons.transformers.c.class, "transform", "transform(Ljava/lang/Object;)Ljava/lang/Object;", 0);
        return new io.reactivex.internal.operators.single.b(k0Var2, new io.reactivex.functions.c() { // from class: in.swiggy.android.tejas.feature.google.directions.a
            @Override // io.reactivex.functions.c
            public final Object apply(Object obj) {
                int i5 = i4;
                Function1 function1 = directionsManager$getDirections$9;
                switch (i5) {
                    case 0:
                        obj.getClass();
                        return (ArrayList) ((DirectionsManager$getDirections$5) function1).invoke(obj);
                    default:
                        obj.getClass();
                        return (ArrayList) ((DirectionsManager$getDirections$9) function1).invoke(obj);
                }
            }
        }, 2);
    }
}
