package com.newrelic.agent.android.sessionReplay.touch;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.models.RRWebRRWebTouchUpDownData;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouchMoveData;
import com.newrelic.agent.android.sessionReplay.models.RecordedTouchData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TouchTracker {
    private RecordedTouchData endTouch;
    private ArrayList<RecordedTouchData> moveTouches = new ArrayList<>();
    private RecordedTouchData startTouch;

    public TouchTracker(RecordedTouchData recordedTouchData) {
        this.startTouch = recordedTouchData;
    }

    public void addEndTouch(RecordedTouchData recordedTouchData) {
        this.endTouch = recordedTouchData;
    }

    public void addMoveTouch(RecordedTouchData recordedTouchData) {
        this.moveTouches.add(recordedTouchData);
    }

    public ArrayList<RRWebTouch> processTouchData() {
        ArrayList<RRWebTouch> arrayList = new ArrayList<>();
        RecordedTouchData recordedTouchData = this.startTouch;
        arrayList.add(new RRWebTouch(this.startTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 7, recordedTouchData.originatingViewId, recordedTouchData.xCoordinate, recordedTouchData.yCoordinate)));
        if (!this.moveTouches.isEmpty()) {
            long j2 = ((RecordedTouchData) l.g(1, this.moveTouches)).timestamp;
            ArrayList arrayList2 = new ArrayList();
            for (RecordedTouchData recordedTouchData2 : this.moveTouches) {
                arrayList2.add(new RRWebTouchMoveData.Position(recordedTouchData2.originatingViewId, recordedTouchData2.xCoordinate, recordedTouchData2.yCoordinate, recordedTouchData2.timestamp - j2));
            }
            arrayList.add(new RRWebTouch(j2, 3, new RRWebTouchMoveData(6, arrayList2)));
        }
        RecordedTouchData recordedTouchData3 = this.endTouch;
        arrayList.add(new RRWebTouch(this.endTouch.timestamp, 3, new RRWebRRWebTouchUpDownData(2, 9, recordedTouchData3.originatingViewId, recordedTouchData3.xCoordinate, recordedTouchData3.yCoordinate)));
        return arrayList;
    }
}
