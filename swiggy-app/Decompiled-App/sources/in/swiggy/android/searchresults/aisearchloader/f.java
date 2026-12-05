package in.swiggy.android.searchresults.aisearchloader;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.e0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f63940a;

    public f(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f63940a = iFeatureFlags;
    }

    public final Map a() {
        d dVar;
        int iIntValue;
        String value = this.f63940a.getValue("android_food_ai_search_loader_config");
        if (value == null) {
            value = "\n        {\n          \"image_replacements\": {\n            \"item_image_1\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img01.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_2\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img02.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_3\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img03.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_4\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img04.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_5\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img05.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_6\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img06.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_7\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img07.png\",\n              \"corner_radius\": 8\n            },\n            \"item_image_8\": {\n              \"image_id\": \"android/static-assets/images/srp_lottie_img/img08.png\",\n              \"corner_radius\": 8\n            }\n          }\n        }\n    ";
        }
        try {
            dVar = (d) m.t().a(value, d.class);
            if (dVar == null) {
                dVar = new d(0);
            }
        } catch (Exception e2) {
            w.l("AiSearchLoaderConfig", e2);
            dVar = new d(0);
        }
        Map imageReplacements = dVar.getImageReplacements();
        if (imageReplacements == null) {
            imageReplacements = p0.c();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : imageReplacements.entrySet()) {
            String str = (String) entry.getKey();
            e eVar = (e) entry.getValue();
            String imageId = eVar.getImageId();
            Pair pair = null;
            if (imageId != null) {
                if (StringsKt.T(imageId)) {
                    imageId = null;
                }
                if (imageId != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        Integer cornerRadius = eVar.getCornerRadius();
                        if (cornerRadius == null || (iIntValue = cornerRadius.intValue()) < 0) {
                            iIntValue = 0;
                        }
                        pair = new Pair(str, new e0(imageId, iIntValue));
                    }
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return p0.n(arrayList);
    }
}
