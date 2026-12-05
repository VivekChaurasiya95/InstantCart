package in.swiggy.android.dodigitalmenu.transformers;

import androidx.work.impl.model.p;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.presentation.dinersone.v2.DigitalMenuConfigResponse;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuLayout;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuTheme;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.LegalDrinkingAgeConfig;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.DigitalMenuConfigEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model.LegalDrinkingAgeConfigEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.transformer.DineoutDigitalMenuConfigTransformer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.transformers.DineoutDigitalMenuConfigModelTransformer$execute$1", f = "DineoutDigitalMenuConfigModelTransformer.kt", l = {PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutDigitalMenuConfigModelTransformer$execute$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46057a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f46058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DigitalMenuConfigResponse f46059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDigitalMenuConfigModelTransformer$execute$1(b bVar, DigitalMenuConfigResponse digitalMenuConfigResponse, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46058c = bVar;
        this.f46059d = digitalMenuConfigResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutDigitalMenuConfigModelTransformer$execute$1 dineoutDigitalMenuConfigModelTransformer$execute$1 = new DineoutDigitalMenuConfigModelTransformer$execute$1(this.f46058c, this.f46059d, dVar);
        dineoutDigitalMenuConfigModelTransformer$execute$1.b = obj;
        return dineoutDigitalMenuConfigModelTransformer$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutDigitalMenuConfigModelTransformer$execute$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RestaurantMenuConfig restaurantMenuConfig;
        DigitalMenuVersion digitalMenuVersion;
        DigitalMenuLayout digitalMenuLayout;
        DigitalMenuTheme digitalMenuTheme;
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46057a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.f.a aVar = in.swiggy.android.tejas.f.Companion;
            DigitalMenuConfigEntity digitalMenuConfigEntity = (DigitalMenuConfigEntity) ((DineoutDigitalMenuConfigTransformer) this.f46058c.b).transform((Object) this.f46059d);
            if (digitalMenuConfigEntity != null) {
                int i3 = a.f46076a[digitalMenuConfigEntity.getVersion().ordinal()];
                if (i3 == 1) {
                    digitalMenuVersion = DigitalMenuVersion.DIGITAL_MENU_VERSION_V1;
                } else {
                    if (i3 != 2) {
                        p.j();
                        return null;
                    }
                    digitalMenuVersion = DigitalMenuVersion.DIGITAL_MENU_VERSION_V2;
                }
                DigitalMenuVersion digitalMenuVersion2 = digitalMenuVersion;
                int i4 = a.b[digitalMenuConfigEntity.getMenuLayout().ordinal()];
                if (i4 == 1) {
                    digitalMenuLayout = DigitalMenuLayout.MENU_LAYOUT_1X1;
                } else if (i4 == 2) {
                    digitalMenuLayout = DigitalMenuLayout.MENU_LAYOUT_2X2;
                } else {
                    if (i4 != 3) {
                        p.j();
                        return null;
                    }
                    digitalMenuLayout = DigitalMenuLayout.MENU_LAYOUT_INVALID;
                }
                DigitalMenuLayout digitalMenuLayout2 = digitalMenuLayout;
                in.swiggy.android.tejas.commons.feature.dineout.digitalmenuconfig.model.DigitalMenuTheme themeInfo = digitalMenuConfigEntity.getThemeInfo();
                if (themeInfo == null) {
                    digitalMenuTheme = DigitalMenuTheme.THEME_DEFAULT;
                } else {
                    int i5 = a.f46077c[themeInfo.ordinal()];
                    if (i5 == 1) {
                        digitalMenuTheme = DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLUE;
                    } else if (i5 == 2) {
                        digitalMenuTheme = DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_GREEN;
                    } else if (i5 == 3) {
                        digitalMenuTheme = DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_ORANGE;
                    } else if (i5 == 4) {
                        digitalMenuTheme = DigitalMenuTheme.THEME_DIGITAL_MENU_BRAND_BLACK;
                    } else {
                        if (i5 != 5) {
                            p.j();
                            return null;
                        }
                        digitalMenuTheme = DigitalMenuTheme.THEME_DEFAULT;
                    }
                    if (digitalMenuTheme == null) {
                        digitalMenuTheme = DigitalMenuTheme.THEME_DEFAULT;
                    }
                }
                DigitalMenuTheme digitalMenuTheme2 = digitalMenuTheme;
                boolean zIsNewPinFlow = digitalMenuConfigEntity.isNewPinFlow();
                LegalDrinkingAgeConfigEntity legalDrinkingAgeConfig = digitalMenuConfigEntity.getLegalDrinkingAgeConfig();
                restaurantMenuConfig = new RestaurantMenuConfig(digitalMenuVersion2, digitalMenuLayout2, digitalMenuTheme2, zIsNewPinFlow, digitalMenuConfigEntity.isNewPaymentFlow(), legalDrinkingAgeConfig != null ? new LegalDrinkingAgeConfig(legalDrinkingAgeConfig.isEnabled(), legalDrinkingAgeConfig.getLegalDrinkingAge(), legalDrinkingAgeConfig.getTitleText(), legalDrinkingAgeConfig.getSubtitleText(), legalDrinkingAgeConfig.getConsentText(), legalDrinkingAgeConfig.getPrimaryButtonText(), legalDrinkingAgeConfig.getSecondaryButtonText(), legalDrinkingAgeConfig.getWindowTimeInSeconds()) : null);
            } else {
                restaurantMenuConfig = new RestaurantMenuConfig(DigitalMenuVersion.DIGITAL_MENU_VERSION_V1, DigitalMenuLayout.MENU_LAYOUT_2X2, DigitalMenuTheme.THEME_DEFAULT, false, false, null);
            }
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(aVar, restaurantMenuConfig, null, 6);
            this.b = null;
            this.f46057a = 1;
            if (hVar.emit(hVarB, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
