package com.swiggy.android.dw.renderer.compose.view.lottie;

import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25641a;
    public final /* synthetic */ Map b;

    public /* synthetic */ d(Map map, int i2) {
        this.f25641a = i2;
        this.b = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f25641a;
        Map map = this.b;
        switch (i2) {
            case 0:
                com.airbnb.lottie.value.b bVar = (com.airbnb.lottie.value.b) obj;
                bVar.getClass();
                String str = (String) map.get(bVar.f14588c);
                return str != null ? str : (CharSequence) bVar.f14588c;
            case 1:
                VariantGroup variantGroup = (VariantGroup) obj;
                variantGroup.getClass();
                Variation variation = (Variation) map.get(variantGroup.mId);
                if (variation != null) {
                    return variation.mId;
                }
                return null;
            default:
                VariantGroup variantGroup2 = (VariantGroup) obj;
                variantGroup2.getClass();
                Variation variation2 = (Variation) map.get(variantGroup2.mId);
                if (variation2 != null) {
                    return variation2.mId;
                }
                return null;
        }
    }
}
