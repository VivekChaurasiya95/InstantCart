package in.juspay.hypersdk.core;

import in.juspay.hyper.core.JsCallback;

/* JADX INFO: loaded from: classes5.dex */
public interface DuiCallback extends JsCallback {
    InflateView getInflateView();

    DuiLogger getLogger();

    void setInGlobalState(String str, Object obj);
}
