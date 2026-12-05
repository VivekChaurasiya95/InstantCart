package com.phonepe.intent.sdk.api;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import krrvc.oohtx;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010%\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001%J\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005HÖ\u0001R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R$\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R$\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/phonepe/intent/sdk/api/B2BPGRequest;", "Landroid/os/Parcelable;", "", "", "getHeaderMaps", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "irjuc", "Ljava/lang/String;", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "data", "cqqlq", "getApiUrl", "setApiUrl", "apiUrl", "chmha", "getCallbackUrl", "setCallbackUrl", "callbackUrl", "jmjou", "getChecksum", "setChecksum", "checksum", "", "rmqfk", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "headers", "Builder", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
public final class B2BPGRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<B2BPGRequest> CREATOR = new Creator();

    /* JADX INFO: renamed from: chmha, reason: collision with root package name and from kotlin metadata */
    public String callbackUrl;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name and from kotlin metadata */
    public String apiUrl;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name and from kotlin metadata */
    public String data;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name and from kotlin metadata */
    public String checksum;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Map<String, String> headers;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J*\u0010\b\u001a\u00020\u00002\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u000e"}, d2 = {"Lcom/phonepe/intent/sdk/api/B2BPGRequest$Builder;", "", "", "data", "apiUrl", "callbackUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "headers", "checksum", "Lcom/phonepe/intent/sdk/api/B2BPGRequest;", "build", "<init>", "()V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public String f25321chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public String f25322cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public String f25323irjuc;

        /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
        public String f25324jmjou;

        /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
        public HashMap<String, String> f25325rmqfk;

        @NotNull
        public final Builder apiUrl(@NotNull String apiUrl) {
            apiUrl.getClass();
            this.f25322cqqlq = apiUrl;
            return this;
        }

        @NotNull
        public final B2BPGRequest build() {
            B2BPGRequest b2BPGRequest = new B2BPGRequest(this.f25323irjuc, this.f25322cqqlq, this.f25321chmha, this.f25324jmjou, new HashMap());
            oohtx.irjuc(b2BPGRequest.getData());
            HashMap<String, String> map = this.f25325rmqfk;
            if (map == null) {
                return b2BPGRequest;
            }
            b2BPGRequest.getHeaders().putAll(map);
            return b2BPGRequest;
        }

        @NotNull
        public final Builder callbackUrl(@NotNull String callbackUrl) {
            callbackUrl.getClass();
            this.f25321chmha = callbackUrl;
            return this;
        }

        @NotNull
        public final Builder checksum(@NotNull String checksum) {
            checksum.getClass();
            this.f25324jmjou = checksum;
            return this;
        }

        @NotNull
        public final Builder data(@NotNull String data) {
            data.getClass();
            this.f25323irjuc = data;
            return this;
        }

        @NotNull
        public final Builder headers(@NotNull HashMap<String, String> headers) {
            headers.getClass();
            this.f25325rmqfk = headers;
            return this;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<B2BPGRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final B2BPGRequest createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new B2BPGRequest(string, string2, string3, string4, linkedHashMap, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final B2BPGRequest[] newArray(int i2) {
            return new B2BPGRequest[i2];
        }
    }

    public B2BPGRequest(String str, String str2, String str3, String str4, Map<String, String> map) {
        this.data = str;
        this.apiUrl = str2;
        this.callbackUrl = str3;
        this.checksum = str4;
        this.headers = map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getApiUrl() {
        return this.apiUrl;
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getChecksum() {
        return this.checksum;
    }

    public final String getData() {
        return this.data;
    }

    @NotNull
    public final Map<String, String> getHeaderMaps() {
        Map<String, String> map = this.headers;
        map.put("X-VERIFY", getChecksum());
        return map;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public final void setCallbackUrl(String str) {
        this.callbackUrl = str;
    }

    public final void setChecksum(String str) {
        this.checksum = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(this.data);
        parcel.writeString(this.apiUrl);
        parcel.writeString(this.callbackUrl);
        parcel.writeString(this.checksum);
        Map<String, String> map = this.headers;
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public /* synthetic */ B2BPGRequest(String str, String str2, String str3, String str4, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, map);
    }
}
