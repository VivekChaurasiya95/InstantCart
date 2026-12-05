package com.moengage.core.internal.security;

import androidx.annotation.Keep;
import com.moengage.core.internal.model.cryptography.b;
import java.util.List;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moengage/core/internal/security/SecurityHandler;", "Lcom/moengage/core/internal/a;", "Lcom/moengage/core/internal/model/cryptography/a;", "cryptographyRequest", "Lcom/moengage/core/internal/model/cryptography/b;", "cryptoText", "(Lcom/moengage/core/internal/model/cryptography/a;)Lcom/moengage/core/internal/model/cryptography/b;", "Ljavax/crypto/SecretKey;", "secretKey", "", "plainTextBytes", "", "encryptUsingSecretKey", "(Ljavax/crypto/SecretKey;[B)Ljava/lang/String;", "encryptedText", "decryptUsingSecretKey", "(Ljavax/crypto/SecretKey;Ljava/lang/String;)[B", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SecurityHandler extends com.moengage.core.internal.a {
    @NotNull
    b cryptoText(@NotNull com.moengage.core.internal.model.cryptography.a cryptographyRequest);

    @NotNull
    byte[] decryptUsingSecretKey(@NotNull SecretKey secretKey, @NotNull String encryptedText);

    String encryptUsingSecretKey(@NotNull SecretKey secretKey, @NotNull byte[] plainTextBytes);

    @Override // com.moengage.core.internal.a
    @NotNull
    /* synthetic */ List getModuleInfo();
}
