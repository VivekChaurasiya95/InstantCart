package com.moengage.core.internal.storage.encrypted;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import com.moengage.core.internal.model.j;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moengage/core/internal/storage/encrypted/EncryptedStorageHandler;", "Lcom/moengage/core/internal/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Lcom/moengage/core/internal/model/j;", "instanceMeta", "Landroid/content/SharedPreferences;", "getEncryptedSharedPreference", "(Landroid/content/Context;Lcom/moengage/core/internal/model/j;)Landroid/content/SharedPreferences;", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface EncryptedStorageHandler extends com.moengage.core.internal.a {
    @NotNull
    SharedPreferences getEncryptedSharedPreference(@NotNull Context context, @NotNull j instanceMeta);

    @Override // com.moengage.core.internal.a
    @NotNull
    /* synthetic */ List getModuleInfo();
}
