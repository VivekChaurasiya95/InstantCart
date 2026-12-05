package com.facebook;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/HttpMethod;", "", "(Ljava/lang/String;I)V", APIConstants.HTTP_REQUEST_TYPE_GET, APIConstants.HTTP_REQUEST_TYPE_POST, "DELETE", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum HttpMethod {
    GET,
    POST,
    DELETE
}
