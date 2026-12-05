package in.swiggy.android.systemcheck.tools;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.gandalf.widgets.v2.Response;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaPresentation;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.scratchcards.model.p;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import in.swiggy.android.tejas.network.utils.i;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66134a;

    public /* synthetic */ c(int i2) {
        this.f66134a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        switch (this.f66134a) {
            case 0:
                return new SecureRandom();
            case 1:
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                return keyStore;
            case 2:
                return CappingMode._init_$_anonymous_();
            case 3:
                return HomeConfig._init_$_anonymous_();
            case 4:
                return CrossButton._childSerializers$_anonymous_();
            case 5:
                return CrossButtonPosition._init_$_anonymous_();
            case 6:
                return TextInfo._childSerializers$_anonymous_();
            case 7:
                return TextInfo._childSerializers$_anonymous_$0();
            case 8:
                in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.a aVar = in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.Companion;
                return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a("#00ffffff");
            case 9:
                return CtaMetaInfo._childSerializers$_anonymous_();
            case 10:
                return CtaMetaInfo._childSerializers$_anonymous_$0();
            case 11:
                return CtaMetaInfo._childSerializers$_anonymous_$1();
            case 12:
                return CtaMetaInfo._childSerializers$_anonymous_$2();
            case 13:
                return CtaMetaInfo._childSerializers$_anonymous_$3();
            case 14:
                return CtaMetaInfo._childSerializers$_anonymous_$4();
            case 15:
                return CtaMetaInfo._childSerializers$_anonymous_$5();
            case 16:
                return CtaPresentation._init_$_anonymous_();
            case 17:
                return new e(in.swiggy.android.tejas.feature.chathead.models.v2.d.INSTANCE, 0);
            case 18:
                Facet.Companion bVar = Facet.INSTANCE;
                MultiLevelFacetType[] multiLevelFacetTypeArrValues = MultiLevelFacetType.values();
                multiLevelFacetTypeArrValues.getClass();
                return new b0("in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType", multiLevelFacetTypeArrValues);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://menu-comparison-fixture.invalid/").build();
                retrofitBuild.getClass();
                Converter converterResponseBodyConverter = i.k().responseBodyConverter(Response.class, new Annotation[0], retrofitBuild);
                converterResponseBodyConverter.getClass();
                return converterResponseBodyConverter;
            case 20:
                return new e(z1.f88597a, 0);
            case 21:
                return new e(z1.f88597a, 0);
            case 22:
                return new e(p.INSTANCE, 0);
            case 23:
                in.swiggy.android.tejas.feature.search.request.srp.a.b bVar2 = in.swiggy.android.tejas.feature.search.request.srp.a.Companion;
                return new e(z1.f88597a, 0);
            case 24:
                in.swiggy.android.tejas.feature.search.request.srp.b.Companion c0124b = in.swiggy.android.tejas.feature.search.request.srp.b.INSTANCE;
                return new e(in.swiggy.android.tejas.feature.search.request.srp.c.a.INSTANCE, 0);
            case 25:
                in.swiggy.android.tejas.feature.search.request.srp.e.Companion bVar3 = in.swiggy.android.tejas.feature.search.request.srp.e.INSTANCE;
                return new e(in.swiggy.android.tejas.feature.search.request.srp.b.a.INSTANCE, 0);
            case 26:
                SubHeaderInfo.Companion companion = SubHeaderInfo.INSTANCE;
                return new e(HalfCardSectionInfo.a.INSTANCE, 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return MartMenuItem._childSerializers$_anonymous_();
            case 28:
                return MartMenuVariation._childSerializers$_anonymous_();
            default:
                return MartMenuVariation._childSerializers$_anonymous_$0();
        }
    }
}
