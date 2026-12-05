package in.swiggy.android.launchApi.aggregated.transformers.error;

import com.swiggy.sf.foundation.gateway.v1.LaunchResponse;
import in.swiggy.android.tejas.api.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.api.c
    public final boolean shouldCheckForErrors(Object obj) {
        LaunchResponse launchResponse = (LaunchResponse) obj;
        return launchResponse.equals(new LaunchResponse(0, null, null, null, null, null, null, null, null, null, null, 2047, null)) || launchResponse.getStatus_code() != 0;
    }
}
