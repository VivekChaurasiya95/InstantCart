package in.swiggy.android.track.v4.network;

import android.content.SharedPreferences;
import dagger.internal.e;
import in.swiggy.android.commons.utils.a;
import in.swiggy.android.track.v4.api.b;
import in.swiggy.android.track.v4.api.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TrackApis_Factory implements e {
    private final e appBuildDetailsProvider;
    private final e errorCheckerProvider;
    private final e errorTransformerProvider;
    private final e exceptionTransformerProvider;
    private final e getWidgetsByIDErrorCheckerProvider;
    private final e getWidgetsByIDErrorTransformerProvider;
    private final e getWidgetsByIDResponseTransformerProvider;
    private final e listingResponseTransformerProvider;
    private final e pollingV2ResponseTransformerProvider;
    private final e pollingWidgetV2ErrorCheckerProvider;
    private final e pollingWidgetV2ErrorTransformerProvider;
    private final e sharedPreferencesProvider;
    private final e trackV4JsonApiProvider;
    private final e trackV4ProtoApiProvider;

    private TrackApis_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9, e eVar10, e eVar11, e eVar12, e eVar13, e eVar14) {
        this.trackV4ProtoApiProvider = eVar;
        this.trackV4JsonApiProvider = eVar2;
        this.appBuildDetailsProvider = eVar3;
        this.listingResponseTransformerProvider = eVar4;
        this.errorTransformerProvider = eVar5;
        this.errorCheckerProvider = eVar6;
        this.exceptionTransformerProvider = eVar7;
        this.getWidgetsByIDErrorCheckerProvider = eVar8;
        this.getWidgetsByIDResponseTransformerProvider = eVar9;
        this.getWidgetsByIDErrorTransformerProvider = eVar10;
        this.sharedPreferencesProvider = eVar11;
        this.pollingV2ResponseTransformerProvider = eVar12;
        this.pollingWidgetV2ErrorCheckerProvider = eVar13;
        this.pollingWidgetV2ErrorTransformerProvider = eVar14;
    }

    public static TrackApis_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, e eVar9, e eVar10, e eVar11, e eVar12, e eVar13, e eVar14) {
        return new TrackApis_Factory(eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14);
    }

    public static TrackApis newInstance(b bVar, c cVar, a aVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.api.c cVar4, in.swiggy.android.tejas.commons.transformers.c cVar5, in.swiggy.android.tejas.api.c cVar6, in.swiggy.android.tejas.commons.transformers.c cVar7, in.swiggy.android.tejas.commons.transformers.c cVar8, SharedPreferences sharedPreferences, in.swiggy.android.tejas.commons.transformers.c cVar9, in.swiggy.android.tejas.api.c cVar10, in.swiggy.android.tejas.commons.transformers.c cVar11) {
        return new TrackApis(bVar, cVar, aVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, sharedPreferences, cVar9, cVar10, cVar11);
    }

    @Override // javax.inject.a
    public TrackApis get() {
        return newInstance((b) this.trackV4ProtoApiProvider.get(), (c) this.trackV4JsonApiProvider.get(), (a) this.appBuildDetailsProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.listingResponseTransformerProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.errorTransformerProvider.get(), (in.swiggy.android.tejas.api.c) this.errorCheckerProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.exceptionTransformerProvider.get(), (in.swiggy.android.tejas.api.c) this.getWidgetsByIDErrorCheckerProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.getWidgetsByIDResponseTransformerProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.getWidgetsByIDErrorTransformerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.pollingV2ResponseTransformerProvider.get(), (in.swiggy.android.tejas.api.c) this.pollingWidgetV2ErrorCheckerProvider.get(), (in.swiggy.android.tejas.commons.transformers.c) this.pollingWidgetV2ErrorTransformerProvider.get());
    }
}
