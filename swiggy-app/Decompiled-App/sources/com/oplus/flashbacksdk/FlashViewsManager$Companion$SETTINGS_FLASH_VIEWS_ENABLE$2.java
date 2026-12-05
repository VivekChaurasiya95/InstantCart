package com.oplus.flashbacksdk;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 2})
final class FlashViewsManager$Companion$SETTINGS_FLASH_VIEWS_ENABLE$2 extends Lambda implements Function0<String> {
    public static final FlashViewsManager$Companion$SETTINGS_FLASH_VIEWS_ENABLE$2 b = new FlashViewsManager$Companion$SETTINGS_FLASH_VIEWS_ENABLE$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte[] bArrDecode = Base64.decode("YWlyX3ZpZXdfdG9nZ2xl", 0);
        bArrDecode.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArrDecode, charset);
    }
}
