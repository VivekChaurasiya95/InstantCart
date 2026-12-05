package com.bureau.devicefingerprint.tools;

import android.content.Context;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0086 ¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bureau/devicefingerprint/tools/NDKMappers;", "", "", "getApplicationId", "()Ljava/lang/String;", "Landroid/content/Context;", LogCategory.CONTEXT, "getSourceDir", "(Landroid/content/Context;)Ljava/lang/String;", "path", "", "isPathReallyExist", "(Ljava/lang/String;)I", "checkFrida", "()I", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NDKMappers {
    public final native int checkFrida();

    @NotNull
    public final native String getApplicationId();

    @NotNull
    public final native String getSourceDir(@NotNull Context context);

    public final native int isPathReallyExist(String path);
}
