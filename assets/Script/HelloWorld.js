cc.Class({
    extends: cc.Component,

    properties: {
        label: {
            default: null,
            type: cc.Label
        },
        button: {
            default: null,
            type: cc.Button
        },
        // defaults, set visually when attaching this script to the Canvas
        text: '你好，2世界!'
    },

    // use this for initialization
    onLoad: function () {
        this.label.string = "Lenox88888888";
        console.log(this.node);

        console.log(this.button);
        this.node.children[4].on('click', function (button) {
            alert('按钮被点击了3' + cc.sys.os);
        }, this);
    },

    // called every frame
    update: function (dt) {

    },
});
