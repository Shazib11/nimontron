var __defProp = Object.defineProperty;
var __name = (target, value) => __defProp(target, "name", { value, configurable: true });

// .wrangler/tmp/pages-c2Zt1j/functionsWorker-0.61615914315273.mjs
import { Writable } from "node:stream";
import { EventEmitter } from "node:events";
var __defProp2 = Object.defineProperty;
var __name2 = /* @__PURE__ */ __name((target, value) => __defProp2(target, "name", { value, configurable: true }), "__name");
// @__NO_SIDE_EFFECTS__
function createNotImplementedError(name) {
  return new Error(`[unenv] ${name} is not implemented yet!`);
}
__name(createNotImplementedError, "createNotImplementedError");
__name2(createNotImplementedError, "createNotImplementedError");
// @__NO_SIDE_EFFECTS__
function notImplemented(name) {
  const fn = /* @__PURE__ */ __name2(() => {
    throw /* @__PURE__ */ createNotImplementedError(name);
  }, "fn");
  return Object.assign(fn, { __unenv__: true });
}
__name(notImplemented, "notImplemented");
__name2(notImplemented, "notImplemented");
// @__NO_SIDE_EFFECTS__
function notImplementedClass(name) {
  return class {
    __unenv__ = true;
    constructor() {
      throw new Error(`[unenv] ${name} is not implemented yet!`);
    }
  };
}
__name(notImplementedClass, "notImplementedClass");
__name2(notImplementedClass, "notImplementedClass");
var _timeOrigin = globalThis.performance?.timeOrigin ?? Date.now();
var _performanceNow = globalThis.performance?.now ? globalThis.performance.now.bind(globalThis.performance) : () => Date.now() - _timeOrigin;
var nodeTiming = {
  name: "node",
  entryType: "node",
  startTime: 0,
  duration: 0,
  nodeStart: 0,
  v8Start: 0,
  bootstrapComplete: 0,
  environment: 0,
  loopStart: 0,
  loopExit: 0,
  idleTime: 0,
  uvMetricsInfo: {
    loopCount: 0,
    events: 0,
    eventsWaiting: 0
  },
  detail: void 0,
  toJSON() {
    return this;
  }
};
var PerformanceEntry = class {
  static {
    __name(this, "PerformanceEntry");
  }
  static {
    __name2(this, "PerformanceEntry");
  }
  __unenv__ = true;
  detail;
  entryType = "event";
  name;
  startTime;
  constructor(name, options) {
    this.name = name;
    this.startTime = options?.startTime || _performanceNow();
    this.detail = options?.detail;
  }
  get duration() {
    return _performanceNow() - this.startTime;
  }
  toJSON() {
    return {
      name: this.name,
      entryType: this.entryType,
      startTime: this.startTime,
      duration: this.duration,
      detail: this.detail
    };
  }
};
var PerformanceMark = class PerformanceMark2 extends PerformanceEntry {
  static {
    __name(this, "PerformanceMark2");
  }
  static {
    __name2(this, "PerformanceMark");
  }
  entryType = "mark";
  constructor() {
    super(...arguments);
  }
  get duration() {
    return 0;
  }
};
var PerformanceMeasure = class extends PerformanceEntry {
  static {
    __name(this, "PerformanceMeasure");
  }
  static {
    __name2(this, "PerformanceMeasure");
  }
  entryType = "measure";
};
var PerformanceResourceTiming = class extends PerformanceEntry {
  static {
    __name(this, "PerformanceResourceTiming");
  }
  static {
    __name2(this, "PerformanceResourceTiming");
  }
  entryType = "resource";
  serverTiming = [];
  connectEnd = 0;
  connectStart = 0;
  decodedBodySize = 0;
  domainLookupEnd = 0;
  domainLookupStart = 0;
  encodedBodySize = 0;
  fetchStart = 0;
  initiatorType = "";
  name = "";
  nextHopProtocol = "";
  redirectEnd = 0;
  redirectStart = 0;
  requestStart = 0;
  responseEnd = 0;
  responseStart = 0;
  secureConnectionStart = 0;
  startTime = 0;
  transferSize = 0;
  workerStart = 0;
  responseStatus = 0;
};
var PerformanceObserverEntryList = class {
  static {
    __name(this, "PerformanceObserverEntryList");
  }
  static {
    __name2(this, "PerformanceObserverEntryList");
  }
  __unenv__ = true;
  getEntries() {
    return [];
  }
  getEntriesByName(_name, _type) {
    return [];
  }
  getEntriesByType(type) {
    return [];
  }
};
var Performance = class {
  static {
    __name(this, "Performance");
  }
  static {
    __name2(this, "Performance");
  }
  __unenv__ = true;
  timeOrigin = _timeOrigin;
  eventCounts = /* @__PURE__ */ new Map();
  _entries = [];
  _resourceTimingBufferSize = 0;
  navigation = void 0;
  timing = void 0;
  timerify(_fn, _options) {
    throw /* @__PURE__ */ createNotImplementedError("Performance.timerify");
  }
  get nodeTiming() {
    return nodeTiming;
  }
  eventLoopUtilization() {
    return {};
  }
  markResourceTiming() {
    return new PerformanceResourceTiming("");
  }
  onresourcetimingbufferfull = null;
  now() {
    if (this.timeOrigin === _timeOrigin) {
      return _performanceNow();
    }
    return Date.now() - this.timeOrigin;
  }
  clearMarks(markName) {
    this._entries = markName ? this._entries.filter((e) => e.name !== markName) : this._entries.filter((e) => e.entryType !== "mark");
  }
  clearMeasures(measureName) {
    this._entries = measureName ? this._entries.filter((e) => e.name !== measureName) : this._entries.filter((e) => e.entryType !== "measure");
  }
  clearResourceTimings() {
    this._entries = this._entries.filter((e) => e.entryType !== "resource" || e.entryType !== "navigation");
  }
  getEntries() {
    return this._entries;
  }
  getEntriesByName(name, type) {
    return this._entries.filter((e) => e.name === name && (!type || e.entryType === type));
  }
  getEntriesByType(type) {
    return this._entries.filter((e) => e.entryType === type);
  }
  mark(name, options) {
    const entry = new PerformanceMark(name, options);
    this._entries.push(entry);
    return entry;
  }
  measure(measureName, startOrMeasureOptions, endMark) {
    let start;
    let end;
    if (typeof startOrMeasureOptions === "string") {
      start = this.getEntriesByName(startOrMeasureOptions, "mark")[0]?.startTime;
      end = this.getEntriesByName(endMark, "mark")[0]?.startTime;
    } else {
      start = Number.parseFloat(startOrMeasureOptions?.start) || this.now();
      end = Number.parseFloat(startOrMeasureOptions?.end) || this.now();
    }
    const entry = new PerformanceMeasure(measureName, {
      startTime: start,
      detail: {
        start,
        end
      }
    });
    this._entries.push(entry);
    return entry;
  }
  setResourceTimingBufferSize(maxSize) {
    this._resourceTimingBufferSize = maxSize;
  }
  addEventListener(type, listener, options) {
    throw /* @__PURE__ */ createNotImplementedError("Performance.addEventListener");
  }
  removeEventListener(type, listener, options) {
    throw /* @__PURE__ */ createNotImplementedError("Performance.removeEventListener");
  }
  dispatchEvent(event) {
    throw /* @__PURE__ */ createNotImplementedError("Performance.dispatchEvent");
  }
  toJSON() {
    return this;
  }
};
var PerformanceObserver = class {
  static {
    __name(this, "PerformanceObserver");
  }
  static {
    __name2(this, "PerformanceObserver");
  }
  __unenv__ = true;
  static supportedEntryTypes = [];
  _callback = null;
  constructor(callback) {
    this._callback = callback;
  }
  takeRecords() {
    return [];
  }
  disconnect() {
    throw /* @__PURE__ */ createNotImplementedError("PerformanceObserver.disconnect");
  }
  observe(options) {
    throw /* @__PURE__ */ createNotImplementedError("PerformanceObserver.observe");
  }
  bind(fn) {
    return fn;
  }
  runInAsyncScope(fn, thisArg, ...args) {
    return fn.call(thisArg, ...args);
  }
  asyncId() {
    return 0;
  }
  triggerAsyncId() {
    return 0;
  }
  emitDestroy() {
    return this;
  }
};
var performance = globalThis.performance && "addEventListener" in globalThis.performance ? globalThis.performance : new Performance();
if (!("__unenv__" in performance)) {
  const proto = Performance.prototype;
  for (const key of Object.getOwnPropertyNames(proto)) {
    if (key !== "constructor" && !(key in performance)) {
      const desc = Object.getOwnPropertyDescriptor(proto, key);
      if (desc) {
        Object.defineProperty(performance, key, desc);
      }
    }
  }
}
globalThis.performance = performance;
globalThis.Performance = Performance;
globalThis.PerformanceEntry = PerformanceEntry;
globalThis.PerformanceMark = PerformanceMark;
globalThis.PerformanceMeasure = PerformanceMeasure;
globalThis.PerformanceObserver = PerformanceObserver;
globalThis.PerformanceObserverEntryList = PerformanceObserverEntryList;
globalThis.PerformanceResourceTiming = PerformanceResourceTiming;
var noop_default = Object.assign(() => {
}, { __unenv__: true });
var _console = globalThis.console;
var _ignoreErrors = true;
var _stderr = new Writable();
var _stdout = new Writable();
var log = _console?.log ?? noop_default;
var info = _console?.info ?? log;
var trace = _console?.trace ?? info;
var debug = _console?.debug ?? log;
var table = _console?.table ?? log;
var error = _console?.error ?? log;
var warn = _console?.warn ?? error;
var createTask = _console?.createTask ?? /* @__PURE__ */ notImplemented("console.createTask");
var clear = _console?.clear ?? noop_default;
var count = _console?.count ?? noop_default;
var countReset = _console?.countReset ?? noop_default;
var dir = _console?.dir ?? noop_default;
var dirxml = _console?.dirxml ?? noop_default;
var group = _console?.group ?? noop_default;
var groupEnd = _console?.groupEnd ?? noop_default;
var groupCollapsed = _console?.groupCollapsed ?? noop_default;
var profile = _console?.profile ?? noop_default;
var profileEnd = _console?.profileEnd ?? noop_default;
var time = _console?.time ?? noop_default;
var timeEnd = _console?.timeEnd ?? noop_default;
var timeLog = _console?.timeLog ?? noop_default;
var timeStamp = _console?.timeStamp ?? noop_default;
var Console = _console?.Console ?? /* @__PURE__ */ notImplementedClass("console.Console");
var _times = /* @__PURE__ */ new Map();
var _stdoutErrorHandler = noop_default;
var _stderrErrorHandler = noop_default;
var workerdConsole = globalThis["console"];
var {
  assert,
  clear: clear2,
  // @ts-expect-error undocumented public API
  context,
  count: count2,
  countReset: countReset2,
  // @ts-expect-error undocumented public API
  createTask: createTask2,
  debug: debug2,
  dir: dir2,
  dirxml: dirxml2,
  error: error2,
  group: group2,
  groupCollapsed: groupCollapsed2,
  groupEnd: groupEnd2,
  info: info2,
  log: log2,
  profile: profile2,
  profileEnd: profileEnd2,
  table: table2,
  time: time2,
  timeEnd: timeEnd2,
  timeLog: timeLog2,
  timeStamp: timeStamp2,
  trace: trace2,
  warn: warn2
} = workerdConsole;
Object.assign(workerdConsole, {
  Console,
  _ignoreErrors,
  _stderr,
  _stderrErrorHandler,
  _stdout,
  _stdoutErrorHandler,
  _times
});
var console_default = workerdConsole;
globalThis.console = console_default;
var hrtime = /* @__PURE__ */ Object.assign(/* @__PURE__ */ __name2(/* @__PURE__ */ __name(function hrtime2(startTime) {
  const now = Date.now();
  const seconds = Math.trunc(now / 1e3);
  const nanos = now % 1e3 * 1e6;
  if (startTime) {
    let diffSeconds = seconds - startTime[0];
    let diffNanos = nanos - startTime[0];
    if (diffNanos < 0) {
      diffSeconds = diffSeconds - 1;
      diffNanos = 1e9 + diffNanos;
    }
    return [diffSeconds, diffNanos];
  }
  return [seconds, nanos];
}, "hrtime2"), "hrtime"), { bigint: /* @__PURE__ */ __name2(/* @__PURE__ */ __name(function bigint() {
  return BigInt(Date.now() * 1e6);
}, "bigint"), "bigint") });
var ReadStream = class {
  static {
    __name(this, "ReadStream");
  }
  static {
    __name2(this, "ReadStream");
  }
  fd;
  isRaw = false;
  isTTY = false;
  constructor(fd) {
    this.fd = fd;
  }
  setRawMode(mode) {
    this.isRaw = mode;
    return this;
  }
};
var WriteStream = class {
  static {
    __name(this, "WriteStream");
  }
  static {
    __name2(this, "WriteStream");
  }
  fd;
  columns = 80;
  rows = 24;
  isTTY = false;
  constructor(fd) {
    this.fd = fd;
  }
  clearLine(dir3, callback) {
    callback && callback();
    return false;
  }
  clearScreenDown(callback) {
    callback && callback();
    return false;
  }
  cursorTo(x, y, callback) {
    callback && typeof callback === "function" && callback();
    return false;
  }
  moveCursor(dx, dy, callback) {
    callback && callback();
    return false;
  }
  getColorDepth(env2) {
    return 1;
  }
  hasColors(count3, env2) {
    return false;
  }
  getWindowSize() {
    return [this.columns, this.rows];
  }
  write(str, encoding, cb) {
    if (str instanceof Uint8Array) {
      str = new TextDecoder().decode(str);
    }
    try {
      console.log(str);
    } catch {
    }
    cb && typeof cb === "function" && cb();
    return false;
  }
};
var NODE_VERSION = "22.14.0";
var Process = class _Process extends EventEmitter {
  static {
    __name(this, "_Process");
  }
  static {
    __name2(this, "Process");
  }
  env;
  hrtime;
  nextTick;
  constructor(impl) {
    super();
    this.env = impl.env;
    this.hrtime = impl.hrtime;
    this.nextTick = impl.nextTick;
    for (const prop of [...Object.getOwnPropertyNames(_Process.prototype), ...Object.getOwnPropertyNames(EventEmitter.prototype)]) {
      const value = this[prop];
      if (typeof value === "function") {
        this[prop] = value.bind(this);
      }
    }
  }
  // --- event emitter ---
  emitWarning(warning, type, code) {
    console.warn(`${code ? `[${code}] ` : ""}${type ? `${type}: ` : ""}${warning}`);
  }
  emit(...args) {
    return super.emit(...args);
  }
  listeners(eventName) {
    return super.listeners(eventName);
  }
  // --- stdio (lazy initializers) ---
  #stdin;
  #stdout;
  #stderr;
  get stdin() {
    return this.#stdin ??= new ReadStream(0);
  }
  get stdout() {
    return this.#stdout ??= new WriteStream(1);
  }
  get stderr() {
    return this.#stderr ??= new WriteStream(2);
  }
  // --- cwd ---
  #cwd = "/";
  chdir(cwd2) {
    this.#cwd = cwd2;
  }
  cwd() {
    return this.#cwd;
  }
  // --- dummy props and getters ---
  arch = "";
  platform = "";
  argv = [];
  argv0 = "";
  execArgv = [];
  execPath = "";
  title = "";
  pid = 200;
  ppid = 100;
  get version() {
    return `v${NODE_VERSION}`;
  }
  get versions() {
    return { node: NODE_VERSION };
  }
  get allowedNodeEnvironmentFlags() {
    return /* @__PURE__ */ new Set();
  }
  get sourceMapsEnabled() {
    return false;
  }
  get debugPort() {
    return 0;
  }
  get throwDeprecation() {
    return false;
  }
  get traceDeprecation() {
    return false;
  }
  get features() {
    return {};
  }
  get release() {
    return {};
  }
  get connected() {
    return false;
  }
  get config() {
    return {};
  }
  get moduleLoadList() {
    return [];
  }
  constrainedMemory() {
    return 0;
  }
  availableMemory() {
    return 0;
  }
  uptime() {
    return 0;
  }
  resourceUsage() {
    return {};
  }
  // --- noop methods ---
  ref() {
  }
  unref() {
  }
  // --- unimplemented methods ---
  umask() {
    throw /* @__PURE__ */ createNotImplementedError("process.umask");
  }
  getBuiltinModule() {
    return void 0;
  }
  getActiveResourcesInfo() {
    throw /* @__PURE__ */ createNotImplementedError("process.getActiveResourcesInfo");
  }
  exit() {
    throw /* @__PURE__ */ createNotImplementedError("process.exit");
  }
  reallyExit() {
    throw /* @__PURE__ */ createNotImplementedError("process.reallyExit");
  }
  kill() {
    throw /* @__PURE__ */ createNotImplementedError("process.kill");
  }
  abort() {
    throw /* @__PURE__ */ createNotImplementedError("process.abort");
  }
  dlopen() {
    throw /* @__PURE__ */ createNotImplementedError("process.dlopen");
  }
  setSourceMapsEnabled() {
    throw /* @__PURE__ */ createNotImplementedError("process.setSourceMapsEnabled");
  }
  loadEnvFile() {
    throw /* @__PURE__ */ createNotImplementedError("process.loadEnvFile");
  }
  disconnect() {
    throw /* @__PURE__ */ createNotImplementedError("process.disconnect");
  }
  cpuUsage() {
    throw /* @__PURE__ */ createNotImplementedError("process.cpuUsage");
  }
  setUncaughtExceptionCaptureCallback() {
    throw /* @__PURE__ */ createNotImplementedError("process.setUncaughtExceptionCaptureCallback");
  }
  hasUncaughtExceptionCaptureCallback() {
    throw /* @__PURE__ */ createNotImplementedError("process.hasUncaughtExceptionCaptureCallback");
  }
  initgroups() {
    throw /* @__PURE__ */ createNotImplementedError("process.initgroups");
  }
  openStdin() {
    throw /* @__PURE__ */ createNotImplementedError("process.openStdin");
  }
  assert() {
    throw /* @__PURE__ */ createNotImplementedError("process.assert");
  }
  binding() {
    throw /* @__PURE__ */ createNotImplementedError("process.binding");
  }
  // --- attached interfaces ---
  permission = { has: /* @__PURE__ */ notImplemented("process.permission.has") };
  report = {
    directory: "",
    filename: "",
    signal: "SIGUSR2",
    compact: false,
    reportOnFatalError: false,
    reportOnSignal: false,
    reportOnUncaughtException: false,
    getReport: /* @__PURE__ */ notImplemented("process.report.getReport"),
    writeReport: /* @__PURE__ */ notImplemented("process.report.writeReport")
  };
  finalization = {
    register: /* @__PURE__ */ notImplemented("process.finalization.register"),
    unregister: /* @__PURE__ */ notImplemented("process.finalization.unregister"),
    registerBeforeExit: /* @__PURE__ */ notImplemented("process.finalization.registerBeforeExit")
  };
  memoryUsage = Object.assign(() => ({
    arrayBuffers: 0,
    rss: 0,
    external: 0,
    heapTotal: 0,
    heapUsed: 0
  }), { rss: /* @__PURE__ */ __name2(() => 0, "rss") });
  // --- undefined props ---
  mainModule = void 0;
  domain = void 0;
  // optional
  send = void 0;
  exitCode = void 0;
  channel = void 0;
  getegid = void 0;
  geteuid = void 0;
  getgid = void 0;
  getgroups = void 0;
  getuid = void 0;
  setegid = void 0;
  seteuid = void 0;
  setgid = void 0;
  setgroups = void 0;
  setuid = void 0;
  // internals
  _events = void 0;
  _eventsCount = void 0;
  _exiting = void 0;
  _maxListeners = void 0;
  _debugEnd = void 0;
  _debugProcess = void 0;
  _fatalException = void 0;
  _getActiveHandles = void 0;
  _getActiveRequests = void 0;
  _kill = void 0;
  _preload_modules = void 0;
  _rawDebug = void 0;
  _startProfilerIdleNotifier = void 0;
  _stopProfilerIdleNotifier = void 0;
  _tickCallback = void 0;
  _disconnect = void 0;
  _handleQueue = void 0;
  _pendingMessage = void 0;
  _channel = void 0;
  _send = void 0;
  _linkedBinding = void 0;
};
var globalProcess = globalThis["process"];
var getBuiltinModule = globalProcess.getBuiltinModule;
var workerdProcess = getBuiltinModule("node:process");
var unenvProcess = new Process({
  env: globalProcess.env,
  hrtime,
  // `nextTick` is available from workerd process v1
  nextTick: workerdProcess.nextTick
});
var { exit, features, platform } = workerdProcess;
var {
  _channel,
  _debugEnd,
  _debugProcess,
  _disconnect,
  _events,
  _eventsCount,
  _exiting,
  _fatalException,
  _getActiveHandles,
  _getActiveRequests,
  _handleQueue,
  _kill,
  _linkedBinding,
  _maxListeners,
  _pendingMessage,
  _preload_modules,
  _rawDebug,
  _send,
  _startProfilerIdleNotifier,
  _stopProfilerIdleNotifier,
  _tickCallback,
  abort,
  addListener,
  allowedNodeEnvironmentFlags,
  arch,
  argv,
  argv0,
  assert: assert2,
  availableMemory,
  binding,
  channel,
  chdir,
  config,
  connected,
  constrainedMemory,
  cpuUsage,
  cwd,
  debugPort,
  disconnect,
  dlopen,
  domain,
  emit,
  emitWarning,
  env,
  eventNames,
  execArgv,
  execPath,
  exitCode,
  finalization,
  getActiveResourcesInfo,
  getegid,
  geteuid,
  getgid,
  getgroups,
  getMaxListeners,
  getuid,
  hasUncaughtExceptionCaptureCallback,
  hrtime: hrtime3,
  initgroups,
  kill,
  listenerCount,
  listeners,
  loadEnvFile,
  mainModule,
  memoryUsage,
  moduleLoadList,
  nextTick,
  off,
  on,
  once,
  openStdin,
  permission,
  pid,
  ppid,
  prependListener,
  prependOnceListener,
  rawListeners,
  reallyExit,
  ref,
  release,
  removeAllListeners,
  removeListener,
  report,
  resourceUsage,
  send,
  setegid,
  seteuid,
  setgid,
  setgroups,
  setMaxListeners,
  setSourceMapsEnabled,
  setuid,
  setUncaughtExceptionCaptureCallback,
  sourceMapsEnabled,
  stderr,
  stdin,
  stdout,
  throwDeprecation,
  title,
  traceDeprecation,
  umask,
  unref,
  uptime,
  version,
  versions
} = unenvProcess;
var _process = {
  abort,
  addListener,
  allowedNodeEnvironmentFlags,
  hasUncaughtExceptionCaptureCallback,
  setUncaughtExceptionCaptureCallback,
  loadEnvFile,
  sourceMapsEnabled,
  arch,
  argv,
  argv0,
  chdir,
  config,
  connected,
  constrainedMemory,
  availableMemory,
  cpuUsage,
  cwd,
  debugPort,
  dlopen,
  disconnect,
  emit,
  emitWarning,
  env,
  eventNames,
  execArgv,
  execPath,
  exit,
  finalization,
  features,
  getBuiltinModule,
  getActiveResourcesInfo,
  getMaxListeners,
  hrtime: hrtime3,
  kill,
  listeners,
  listenerCount,
  memoryUsage,
  nextTick,
  on,
  off,
  once,
  pid,
  platform,
  ppid,
  prependListener,
  prependOnceListener,
  rawListeners,
  release,
  removeAllListeners,
  removeListener,
  report,
  resourceUsage,
  setMaxListeners,
  setSourceMapsEnabled,
  stderr,
  stdin,
  stdout,
  title,
  throwDeprecation,
  traceDeprecation,
  umask,
  uptime,
  version,
  versions,
  // @ts-expect-error old API
  domain,
  initgroups,
  moduleLoadList,
  reallyExit,
  openStdin,
  assert: assert2,
  binding,
  send,
  exitCode,
  channel,
  getegid,
  geteuid,
  getgid,
  getgroups,
  getuid,
  setegid,
  seteuid,
  setgid,
  setgroups,
  setuid,
  permission,
  mainModule,
  _events,
  _eventsCount,
  _exiting,
  _maxListeners,
  _debugEnd,
  _debugProcess,
  _fatalException,
  _getActiveHandles,
  _getActiveRequests,
  _kill,
  _preload_modules,
  _rawDebug,
  _startProfilerIdleNotifier,
  _stopProfilerIdleNotifier,
  _tickCallback,
  _disconnect,
  _handleQueue,
  _pendingMessage,
  _channel,
  _send,
  _linkedBinding
};
var process_default = _process;
globalThis.process = process_default;
var ready = null;
function db(env2) {
  if (!env2.DB) return Promise.resolve(null);
  ready ||= env2.DB.batch([
    "CREATE TABLE IF NOT EXISTS settings(k TEXT PRIMARY KEY, v TEXT NOT NULL)",
    "CREATE TABLE IF NOT EXISTS orders(id INTEGER PRIMARY KEY AUTOINCREMENT, at INTEGER NOT NULL, a TEXT, b TEXT, date TEXT, type TEXT, tpl TEXT, kind TEXT, lang TEXT, src TEXT, ref TEXT, status TEXT NOT NULL DEFAULT 'new', note TEXT NOT NULL DEFAULT '')",
    "CREATE TABLE IF NOT EXISTS stats(day TEXT NOT NULL, path TEXT NOT NULL, n INTEGER NOT NULL, PRIMARY KEY(day,path))",
    "CREATE TABLE IF NOT EXISTS words(id INTEGER PRIMARY KEY AUTOINCREMENT, occ TEXT NOT NULL, bn TEXT NOT NULL, en TEXT NOT NULL, at INTEGER NOT NULL)",
    "CREATE TABLE IF NOT EXISTS hits(k TEXT NOT NULL, at INTEGER NOT NULL)",
    "CREATE INDEX IF NOT EXISTS hits_k ON hits(k,at)"
  ].map((q) => env2.DB.prepare(q))).catch((e) => {
    ready = null;
    throw e;
  });
  return ready.then(() => env2.DB);
}
__name(db, "db");
__name2(db, "db");
var dhaka = /* @__PURE__ */ __name2(() => {
  const n = new Date(Date.now() + 6 * 36e5);
  return [n.getUTCFullYear(), n.getUTCMonth() + 1, n.getUTCDate()];
}, "dhaka");
var iso = /* @__PURE__ */ __name2((d) => d[0] + "-" + String(d[1]).padStart(2, "0") + "-" + String(d[2]).padStart(2, "0"), "iso");
var DEFAULTS = { WHATSAPP: "", FACEBOOK: "", PAY: "", PIXEL_ID: "", APK: "", OFFER: "", OFFER_EN: "", HERO: "", GSC: "", OFF: [], PRICE: { video: 499, cartoon: 999, custom: 2499 } };
async function settings(D) {
  const r = D && await D.prepare("SELECT v FROM settings WHERE k='site'").first();
  let s = {};
  try {
    s = r ? JSON.parse(r.v) : {};
  } catch {
  }
  return { ...DEFAULTS, ...s, PRICE: { ...DEFAULTS.PRICE, ...s.PRICE || {} } };
}
__name(settings, "settings");
__name2(settings, "settings");
var hex = /* @__PURE__ */ __name2((b) => [...new Uint8Array(b)].map((x) => x.toString(16).padStart(2, "0")).join(""), "hex");
async function hmac(key, msg) {
  const e = new TextEncoder(), k = await crypto.subtle.importKey("raw", e.encode(key), { name: "HMAC", hash: "SHA-256" }, false, ["sign"]);
  return crypto.subtle.sign("HMAC", k, e.encode(msg));
}
__name(hmac, "hmac");
__name2(hmac, "hmac");
var mac = /* @__PURE__ */ __name2(async (key, msg) => hex(await hmac(key, msg)), "mac");
function same(a, b) {
  if (typeof a !== "string" || typeof b !== "string" || a.length !== b.length) return false;
  let r = 0;
  for (let i = 0; i < a.length; i++) r |= a.charCodeAt(i) ^ b.charCodeAt(i);
  return r === 0;
}
__name(same, "same");
__name2(same, "same");
async function limit(env2, D, request, name, max, secs) {
  const k = name + ":" + (await mac(env2.CODE_KEY || "x", "ip|" + (request.headers.get("cf-connecting-ip") || ""))).slice(0, 24), now = Math.floor(Date.now() / 1e3);
  const r = await D.prepare("SELECT COUNT(*) n FROM hits WHERE k=? AND at>?").bind(k, now - secs).first();
  if (r.n >= max) return false;
  await D.batch([D.prepare("INSERT INTO hits(k,at) VALUES(?,?)").bind(k, now), D.prepare("DELETE FROM hits WHERE at<?").bind(now - 86400)]);
  return true;
}
__name(limit, "limit");
__name2(limit, "limit");
var clean = /* @__PURE__ */ __name2((s, n = 80) => String(s ?? "").normalize("NFC").replace(/[\u0000-\u001f]+/g, " ").trim().replace(/\s+/g, " ").slice(0, n), "clean");
async function makeCode(key, kind, a, b, date) {
  return String(new DataView(await hmac(key, ["v1", kind, a, b, date].join("|"))).getUint32(0) % 9e7 + 1e7);
}
__name(makeCode, "makeCode");
__name2(makeCode, "makeCode");
var json = /* @__PURE__ */ __name2((o, status = 200, h = {}) => new Response(JSON.stringify(o), { status, headers: { "content-type": "application/json; charset=utf-8", "cache-control": "no-store", ...h } }), "json");
async function body(request, max = 4e3) {
  if (!/^application\/json/.test(request.headers.get("content-type") || "")) return null;
  const t = await request.text();
  if (t.length > max) return null;
  try {
    const o = JSON.parse(t);
    return o && typeof o === "object" ? o : null;
  } catch {
    return null;
  }
}
__name(body, "body");
__name2(body, "body");
var TPL = ["dorja", "kham", "moyur", "nodi", "jamdani", "rickshaw", "jonmodin", "cartoon"];
var OCC = ["wedding", "holud", "bou", "birthday", "onno", "aqiqa", "anniv"];
var DAYS = 30;
var get = /* @__PURE__ */ __name2(async (D, k) => {
  const r = await D.prepare("SELECT v FROM settings WHERE k=?").bind(k).first();
  return r ? JSON.parse(r.v) : null;
}, "get");
var put = /* @__PURE__ */ __name2((D, k, v) => D.prepare("INSERT INTO settings(k,v) VALUES(?,?) ON CONFLICT(k) DO UPDATE SET v=excluded.v").bind(k, JSON.stringify(v)).run(), "put");
var cookie = /* @__PURE__ */ __name2((v, age) => ({ "set-cookie": `adm=${v}; Path=/api/admin; HttpOnly; Secure; SameSite=Strict; Max-Age=${age}` }), "cookie");
async function token(env2, adm) {
  const x = Math.floor(Date.now() / 1e3) + DAYS * 86400;
  return x + "." + await mac(env2.CODE_KEY, `adm|${x}|${adm.ver}`);
}
__name(token, "token");
__name2(token, "token");
async function signed(env2, request, adm) {
  const m = (request.headers.get("cookie") || "").match(/(?:^|;\s*)adm=(\d+)\.([0-9a-f]{64})/);
  return !!(adm && m && +m[1] > Date.now() / 1e3 && same(m[2], await mac(env2.CODE_KEY, `adm|${m[1]}|${adm.ver}`)));
}
__name(signed, "signed");
__name2(signed, "signed");
var okdk = /* @__PURE__ */ __name2((q) => typeof q?.dk === "string" && /^[0-9a-f]{64}$/.test(q.dk), "okdk");
async function onRequest({ request, env: env2, params }) {
  if (!env2.CODE_KEY || !env2.DB) return json({ error: "setup" }, 503);
  const D = await db(env2), act = (params.path || []).join("/"), adm = await get(D, "admin"), M2 = request.method;
  if (M2 === "GET" && act === "state") return json({ setup: !adm, salt: adm?.salt || null, in: await signed(env2, request, adm) });
  if (M2 === "POST") {
    const o = request.headers.get("origin");
    if (!o || o !== new URL(request.url).origin) return json({ error: "origin" }, 403);
  }
  if (M2 === "POST" && act === "setup") {
    if (adm) return json({ error: "done" }, 409);
    if (!await limit(env2, D, request, "setup", 10, 3600)) return json({ error: "wait" }, 429);
    const q2 = await body(request);
    if (!env2.SETUP_KEY || !same(String(q2?.token || ""), env2.SETUP_KEY)) return json({ error: "token" }, 403);
    if (!okdk(q2) || !/^[0-9a-f]{32}$/.test(q2.salt)) return json({ error: "bad" }, 400);
    const a = { salt: q2.salt, hash: await mac(env2.CODE_KEY, "pw|" + q2.dk), ver: crypto.randomUUID() };
    await put(D, "admin", a);
    return json({ ok: true }, 200, cookie(await token(env2, a), DAYS * 86400));
  }
  if (M2 === "POST" && act === "login") {
    if (!adm) return json({ error: "setup" }, 409);
    if (!await limit(env2, D, request, "login", 8, 900)) return json({ error: "wait" }, 429);
    const q2 = await body(request);
    if (!okdk(q2) || !same(adm.hash, await mac(env2.CODE_KEY, "pw|" + q2.dk))) return json({ error: "wrong" }, 403);
    return json({ ok: true }, 200, cookie(await token(env2, adm), DAYS * 86400));
  }
  if (M2 === "POST" && act === "logout") return json({ ok: true }, 200, cookie("x", 0));
  if (!await signed(env2, request, adm)) return json({ error: "login" }, 401);
  if (M2 === "GET" && act === "data") {
    const from = iso(dhaka()), d30 = new Date(Date.now() + 6 * 36e5 - 29 * 864e5).toISOString().slice(0, 10);
    const [o, s, t, w, c] = await D.batch([D.prepare("SELECT * FROM orders ORDER BY id DESC LIMIT 300"), D.prepare("SELECT day,SUM(n) n FROM stats WHERE day>=? GROUP BY day ORDER BY day").bind(d30), D.prepare("SELECT path,SUM(n) n FROM stats WHERE day>=? GROUP BY path ORDER BY n DESC LIMIT 12").bind(d30), D.prepare("SELECT * FROM words ORDER BY id DESC"), D.prepare("SELECT status,COUNT(*) n FROM orders GROUP BY status")]);
    return json({ today: from, site: await settings(D), orders: o.results, days: s.results, top: t.results, words: w.results, count: c.results });
  }
  if (M2 !== "POST") return json({ error: "none" }, 404);
  const q = await body(request, 12e3);
  if (!q) return json({ error: "bad" }, 400);
  if (act === "settings") {
    const url = /* @__PURE__ */ __name2((s2) => {
      s2 = clean(s2, 300);
      return /^https:\/\/[^\s"'<>]+$/.test(s2) ? s2 : "";
    }, "url"), num = /* @__PURE__ */ __name2((n, f) => Number.isFinite(+n) && +n >= 0 && +n < 1e7 ? Math.round(+n) : f, "num"), old = await settings(D);
    let wa = String(q.WHATSAPP || "").replace(/[০-৯]/g, (c) => "\u09E6\u09E7\u09E8\u09E9\u09EA\u09EB\u09EC\u09ED\u09EE\u09EF".indexOf(c)).replace(/\D/g, "");
    if (/^01\d{9}$/.test(wa)) wa = "88" + wa;
    if (wa && !/^\d{10,15}$/.test(wa)) return json({ error: "wa" }, 400);
    const s = { WHATSAPP: wa, FACEBOOK: url(q.FACEBOOK), PAY: clean(q.PAY, 120), PIXEL_ID: String(q.PIXEL_ID || "").replace(/\D/g, "").slice(0, 20), APK: url(q.APK), OFFER: clean(q.OFFER, 160), OFFER_EN: clean(q.OFFER_EN, 160), HERO: TPL.includes(q.HERO) ? q.HERO : "", GSC: clean(q.GSC, 100).replace(/[^\w-]/g, ""), OFF: Array.isArray(q.OFF) ? TPL.filter((k) => q.OFF.includes(k)) : [], PRICE: { video: num(q.PRICE?.video, old.PRICE.video), cartoon: num(q.PRICE?.cartoon, old.PRICE.cartoon), custom: num(q.PRICE?.custom, old.PRICE.custom) } };
    if (s.OFF.length >= TPL.length) s.OFF = [];
    if (s.OFF.includes(s.HERO)) s.HERO = "";
    await put(D, "site", s);
    return json({ ok: true, site: s });
  }
  if (act === "order") {
    if (!["new", "paid", "done", "no"].includes(q.status)) return json({ error: "bad" }, 400);
    await D.prepare("UPDATE orders SET status=?, note=? WHERE id=?").bind(q.status, clean(q.note, 200), +q.id | 0).run();
    return json({ ok: true });
  }
  if (act === "order-delete") {
    await D.prepare("DELETE FROM orders WHERE id=?").bind(+q.id | 0).run();
    return json({ ok: true });
  }
  if (act === "code") {
    const a = clean(q.a), b = clean(q.b), d = String(q.date || ""), k = q.kind === "cartoon" ? "cartoon" : "video";
    if (!a || !/^\d{4}-\d\d-\d\d$/.test(d)) return json({ error: "bad" }, 400);
    return json({ ok: true, code: await makeCode(env2.CODE_KEY, k, a, b, d) });
  }
  if (act === "word") {
    const bn2 = clean(q.bn, 500), en = clean(q.en, 500);
    if (!bn2 || !OCC.includes(q.occ)) return json({ error: "bad" }, 400);
    await D.prepare("INSERT INTO words(occ,bn,en,at) VALUES(?,?,?,?)").bind(q.occ, bn2, en, Math.floor(Date.now() / 1e3)).run();
    return json({ ok: true });
  }
  if (act === "word-delete") {
    await D.prepare("DELETE FROM words WHERE id=?").bind(+q.id | 0).run();
    return json({ ok: true });
  }
  if (act === "password") {
    if (!okdk(q) || !/^[0-9a-f]{32}$/.test(q.salt) || !same(adm.hash, await mac(env2.CODE_KEY, "pw|" + q.old))) return json({ error: "wrong" }, 403);
    const a = { salt: q.salt, hash: await mac(env2.CODE_KEY, "pw|" + q.dk), ver: crypto.randomUUID() };
    await put(D, "admin", a);
    return json({ ok: true }, 200, cookie(await token(env2, a), DAYS * 86400));
  }
  return json({ error: "none" }, 404);
}
__name(onRequest, "onRequest");
__name2(onRequest, "onRequest");
async function onRequestPost({ request, env: env2 }) {
  if (!env2.CODE_KEY) return json({ ok: false, error: "setup" }, 503);
  const q = await body(request, 2e3);
  if (!q) return json({ ok: false }, 400);
  const a = clean(q.a), b = clean(q.b), date = String(q.date ?? ""), code = String(q.code ?? "");
  if (!a || !/^\d{4}-\d\d-\d\d$/.test(date) || !/^\d{8}$/.test(code)) return json({ ok: false });
  try {
    const D = await db(env2);
    if (D && !await limit(env2, D, request, "code", 30, 3600)) return json({ ok: false, error: "wait" }, 429);
  } catch (e) {
    console.error(e);
  }
  for (const kind of ["cartoon", "video"]) if (code === await makeCode(env2.CODE_KEY, kind, a, b, date)) return json({ ok: true, kind });
  return json({ ok: false });
}
__name(onRequestPost, "onRequestPost");
__name2(onRequestPost, "onRequestPost");
async function onRequestPost2({ request, env: env2 }) {
  const q = await body(request, 2e3);
  if (!q) return json({ ok: false }, 400);
  const D = await db(env2);
  if (!D) return json({ ok: false }, 503);
  if (!await limit(env2, D, request, "order", 12, 3600)) return json({ ok: false }, 429);
  const kind = ["video", "cartoon", "custom"].includes(q.kind) ? q.kind : "video", date = /^\d{4}-\d\d-\d\d$/.test(q.date) ? q.date : "";
  await D.prepare("INSERT INTO orders(at,a,b,date,type,tpl,kind,lang,src,ref) VALUES(?,?,?,?,?,?,?,?,?,?)").bind(Math.floor(Date.now() / 1e3), clean(q.a), clean(q.b), date, clean(q.type, 12), clean(q.tpl, 12), kind, q.lang === "en" ? "en" : "bn", q.src === "app" ? "app" : "web", clean(q.ref, 60)).run();
  return json({ ok: true });
}
__name(onRequestPost2, "onRequestPost2");
__name2(onRequestPost2, "onRequestPost");
String.prototype.equals = function(o) {
  return String(this) === String(o);
};
function rep(s, a, b) {
  return String(s).split(a).join(b);
}
__name(rep, "rep");
__name2(rep, "rep");
var EN = typeof document !== "undefined" && document.documentElement.lang === "en";
var TRM = new Map(typeof DICT === "undefined" ? [] : DICT);
function bn(s) {
  s = rep(s, "0", "\u09E6");
  s = rep(s, "1", "\u09E7");
  s = rep(s, "2", "\u09E8");
  s = rep(s, "3", "\u09E9");
  s = rep(s, "4", "\u09EA");
  s = rep(s, "5", "\u09EB");
  s = rep(s, "6", "\u09EC");
  s = rep(s, "7", "\u09ED");
  s = rep(s, "8", "\u09EE");
  s = rep(s, "9", "\u09EF");
  return s;
}
__name(bn, "bn");
__name2(bn, "bn");
function jdn(y, m, d) {
  let a = Math.floor((14 - m) / 12);
  let yy = y + 4800 - a;
  let mm = m + 12 * a - 3;
  return Math.floor(d + Math.floor((153 * mm + 2) / 5) + 365 * yy + Math.floor(yy / 4) - Math.floor(yy / 100) + Math.floor(yy / 400) - 32045);
}
__name(jdn, "jdn");
__name2(jdn, "jdn");
function bangla(y, m, d) {
  let by = m > 4 || m == 4 && d >= 14 ? y : y - 1;
  let k = jdn(y, m, d) - jdn(by, 4, 14);
  let lp = (by + 1) % 4 == 0 && (by + 1) % 100 != 0 || (by + 1) % 400 == 0;
  let n = ["\u09AC\u09C8\u09B6\u09BE\u0996", "\u099C\u09CD\u09AF\u09C8\u09B7\u09CD\u09A0", "\u0986\u09B7\u09BE\u09A2\u09BC", "\u09B6\u09CD\u09B0\u09BE\u09AC\u09A3", "\u09AD\u09BE\u09A6\u09CD\u09B0", "\u0986\u09B6\u09CD\u09AC\u09BF\u09A8", "\u0995\u09BE\u09B0\u09CD\u09A4\u09BF\u0995", "\u0985\u0997\u09CD\u09B0\u09B9\u09BE\u09AF\u09BC\u09A3", "\u09AA\u09CC\u09B7", "\u09AE\u09BE\u0998", "\u09AB\u09BE\u09B2\u09CD\u0997\u09C1\u09A8", "\u099A\u09C8\u09A4\u09CD\u09B0"];
  let i = 0;
  for (let q = 0; q < 11; q++) {
    let L = q < 6 ? 31 : q == 10 ? lp ? 30 : 29 : 30;
    if (k >= L && i == q) {
      k = k - L;
      i = i + 1;
    }
  }
  return bn("" + (k + 1)) + " " + n[i] + " " + bn("" + (by - 593));
}
__name(bangla, "bangla");
__name2(bangla, "bangla");
var ROWS = [
  "wedding#\u09AA\u09B0\u09AE \u0995\u09B0\u09C1\u09A3\u09BE\u09AE\u09AF\u09BC\u09C7\u09B0 \u0985\u09B6\u09C7\u09B7 \u09B0\u09B9\u09AE\u09A4\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u09B8\u09AE\u09AF\u09BC] \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u099B\u09C7\u09B2\u09C7 [\u09AC\u09B0] \u0993 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09B6\u09C1\u09AD \u09AC\u09BF\u09AC\u09BE\u09B9\u0964 \u0986\u09AA\u09A8\u09BE\u09B0 \u09A6\u09CB\u09AF\u09BC\u09BE \u0986\u09B0 \u0989\u09AA\u09B8\u09CD\u09A5\u09BF\u09A4\u09BF \u099B\u09BE\u09A1\u09BC\u09BE \u098F\u0987 \u0986\u09A8\u09A8\u09CD\u09A6 \u09AA\u09C2\u09B0\u09CD\u09A3 \u09B9\u09AC\u09C7 \u09A8\u09BE\u0964 \u09B8\u09AA\u09B0\u09BF\u09AC\u09BE\u09B0\u09C7 \u0986\u09B8\u09AC\u09C7\u09A8, \u0987\u09A8\u09B6\u09BE\u0986\u09B2\u09CD\u09B2\u09BE\u09B9\u0964#By the grace of the Almighty, our son [groom] will marry [bride] on [date] at [time]. Our joy will not be complete without your prayers and your presence. Please come with your family.",
  "holud#\u09B9\u09B2\u09C1\u09A6\u09C7\u09B0 \u09B0\u0999\u09C7, \u0997\u09BE\u09A8\u09C7\u09B0 \u09A4\u09BE\u09B2\u09C7, \u09B9\u09BE\u09B8\u09BF\u09B0 \u09B0\u09CB\u09B2\u09C7 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u098F\u0995\u099F\u09BE \u09B8\u09A8\u09CD\u09A7\u09CD\u09AF\u09BE \u099A\u09BE\u0987\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u0995\u09A8\u09C7]-\u098F\u09B0 \u0997\u09BE\u09AF\u09BC\u09C7 \u09B9\u09B2\u09C1\u09A6\u0964 \u09B9\u09B2\u09C1\u09A6 \u09AC\u09BE \u0995\u09AE\u09B2\u09BE \u09AA\u09CB\u09B6\u09BE\u0995 \u09AA\u09B0\u09C7 \u099A\u09B2\u09C7 \u0986\u09B8\u09C1\u09A8\u0964#We want one evening of yellow, music and laughter. Join us for the Gaye Holud of [bride] on [date]. Wear yellow or orange, and come ready to dance.",
  "birthday#\u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u099B\u09CB\u099F\u09CD\u099F [\u09A8\u09BE\u09AE] [\u09AC\u09AF\u09BC\u09B8] \u09AC\u099B\u09B0\u09C7 \u09AA\u09BE \u09A6\u09BF\u099A\u09CD\u099B\u09C7! \u0995\u09C7\u0995 \u0995\u09BE\u099F\u09BE [\u09B8\u09AE\u09AF\u09BC], \u09A4\u09BE\u09B0 \u0986\u0997\u09C7\u0987 \u099A\u09B2\u09C7 \u0986\u09B8\u09AC\u09C7\u09A8\u0964 \u0989\u09AA\u09B9\u09BE\u09B0 \u09A8\u09AF\u09BC, \u0986\u09AA\u09A8\u09BE\u09B0 \u0986\u09A6\u09B0\u099F\u09BE\u0987 \u0993\u09B0 \u09B8\u09AC\u099A\u09C7\u09AF\u09BC\u09C7 \u09A6\u09B0\u0995\u09BE\u09B0\u0964#Our little [name] is turning [age]! We cut the cake at [time], so please come a little early. No gifts needed, your love is what matters most.",
  "bou#\u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u0998\u09B0\u09C7 \u09A8\u09A4\u09C1\u09A8 \u09AC\u0989 \u098F\u09B8\u09C7\u099B\u09C7\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u09B8\u09AE\u09AF\u09BC] \u09AC\u0989\u09AD\u09BE\u09A4\u09C7\u09B0 \u0986\u09AF\u09BC\u09CB\u099C\u09A8\u09C7 \u0986\u09AA\u09A8\u09BF \u09B8\u09AA\u09B0\u09BF\u09AC\u09BE\u09B0\u09C7 \u098F\u09B8\u09C7 \u09A8\u09A4\u09C1\u09A8 \u099C\u09C0\u09AC\u09A8\u09C7\u09B0 \u099C\u09A8\u09CD\u09AF \u09A6\u09CB\u09AF\u09BC\u09BE \u0995\u09B0\u09C7 \u09AF\u09BE\u09AC\u09C7\u09A8\u0964#Our home has welcomed a new bride. Please join us with your family for the reception on [date] at [time], and bless the couple as they begin their life together.",
  "onno#\u0986\u09AE\u09BE\u09A6\u09C7\u09B0 [\u09A8\u09BE\u09AE]-\u098F\u09B0 \u09AE\u09C1\u0996\u09C7 \u09AA\u09CD\u09B0\u09A5\u09AE \u09AD\u09BE\u09A4 \u0989\u09A0\u09AC\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996]\u0964 \u09AC\u09A1\u09BC\u09A6\u09C7\u09B0 \u0986\u09B6\u09C0\u09B0\u09CD\u09AC\u09BE\u09A6\u09C7 \u09B6\u09C1\u09B0\u09C1 \u09B9\u09CB\u0995 \u0993\u09B0 \u09A8\u09A4\u09C1\u09A8 \u09B8\u09CD\u09AC\u09BE\u09A6\u09C7\u09B0 \u09AA\u09A5\u099A\u09B2\u09BE\u0964 \u0986\u09AA\u09A8\u09BE\u09B0 \u0989\u09AA\u09B8\u09CD\u09A5\u09BF\u09A4\u09BF \u098F\u0995\u09BE\u09A8\u09CD\u09A4 \u0995\u09BE\u09AE\u09A8\u09BE \u0995\u09B0\u09BF\u0964#Our [name] will taste rice for the first time on [date]. May this new journey begin with the blessings of the elders. We warmly look forward to seeing you.",
  "wedding#\u09AA\u09CD\u09B0\u099C\u09BE\u09AA\u09A4\u09BF\u09B0 \u0986\u09B6\u09C0\u09B0\u09CD\u09AC\u09BE\u09A6\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996] \u0997\u09CB\u09A7\u09C2\u09B2\u09BF \u09B2\u0997\u09CD\u09A8\u09C7 [\u09AC\u09B0] \u0993 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09B6\u09C1\u09AD \u09AA\u09B0\u09BF\u09A3\u09AF\u09BC\u0964 \u0986\u09AA\u09A8\u09BE\u09B0 \u0986\u09B6\u09C0\u09B0\u09CD\u09AC\u09BE\u09A6\u09C7 \u0993\u09A6\u09C7\u09B0 \u09A8\u09A4\u09C1\u09A8 \u099C\u09C0\u09AC\u09A8 \u09B8\u09C1\u09A8\u09CD\u09A6\u09B0 \u09B9\u09CB\u0995\u0964#With the blessings of Prajapati, [groom] and [bride] will be married at dusk on [date]. May your good wishes make their new life beautiful.",
  "aqiqa#\u0986\u09B2\u09B9\u09BE\u09AE\u09A6\u09C1\u09B2\u09BF\u09B2\u09CD\u09B2\u09BE\u09B9, \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u0998\u09B0 \u0986\u09B2\u09CB \u0995\u09B0\u09C7 \u098F\u09B8\u09C7\u099B\u09C7 [\u09A8\u09BE\u09AE]\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u0993\u09B0 \u0986\u0995\u09BF\u0995\u09BE \u0989\u09AA\u09B2\u0995\u09CD\u09B7\u09C7 \u0986\u09AA\u09A8\u09BF \u09B8\u09AA\u09B0\u09BF\u09AC\u09BE\u09B0\u09C7 \u0986\u09AE\u09A8\u09CD\u09A4\u09CD\u09B0\u09BF\u09A4\u0964 \u0993\u09B0 \u099C\u09A8\u09CD\u09AF \u09A6\u09CB\u09AF\u09BC\u09BE \u0995\u09B0\u09AC\u09C7\u09A8\u0964#Alhamdulillah, [name] has filled our home with light. You and your family are invited to the Aqiqah on [date]. Please keep our child in your prayers.",
  "anniv#\u098F\u0995\u09B8\u0999\u09CD\u0997\u09C7 [\u09B8\u0982\u0996\u09CD\u09AF\u09BE] \u09AC\u099B\u09B0! \u099D\u0997\u09A1\u09BC\u09BE, \u0985\u09AD\u09BF\u09AE\u09BE\u09A8, \u099A\u09BE \u0986\u09B0 \u09B9\u09BE\u09B8\u09BF \u09AE\u09BF\u09B2\u09BF\u09AF\u09BC\u09C7 \u09A6\u09BE\u09B0\u09C1\u09A3 \u098F\u0995\u099F\u09BE \u09AA\u09A5\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09B8\u09A8\u09CD\u09A7\u09CD\u09AF\u09BE\u09AF\u09BC \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u09B8\u0999\u09CD\u0997\u09C7 \u09B8\u09C7\u0987 \u0997\u09B2\u09CD\u09AA\u09C7 \u09AC\u09B8\u09AC\u09C7\u09A8\u0964#[number] years together! Small fights, long talks, endless tea and a lot of laughter. Come and share the story with us on the evening of [date].",
  "holud#\u09AC\u09BE\u099F\u09BE \u09B9\u09B2\u09C1\u09A6 \u09A4\u09C8\u09B0\u09BF, \u0997\u09BE\u09A8\u09C7\u09B0 \u09A4\u09BE\u09B2\u09BF\u0995\u09BE \u09A4\u09C8\u09B0\u09BF, \u09B6\u09C1\u09A7\u09C1 \u0986\u09AA\u09A8\u09BF \u09AC\u09BE\u0995\u09BF\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09B8\u09A8\u09CD\u09A7\u09CD\u09AF\u09BE [\u09B8\u09AE\u09AF\u09BC] \u09A5\u09C7\u0995\u09C7 [\u09AC\u09B0]-\u098F\u09B0 \u0997\u09BE\u09AF\u09BC\u09C7 \u09B9\u09B2\u09C1\u09A6, [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964#The turmeric is ground and the playlist is ready. Only you are missing. [groom]'s Holud night starts at [time] on [date], at [venue].",
  "wedding#\u09A6\u09C1\u0987 \u09AA\u09B0\u09BF\u09AC\u09BE\u09B0, \u098F\u0995 \u0989\u09A0\u09CB\u09A8, \u098F\u0995\u099F\u09BE \u09A8\u09A4\u09C1\u09A8 \u0997\u09B2\u09CD\u09AA\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] [\u09AC\u09B0] \u0993 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7\u09A4\u09C7 \u0986\u09AA\u09A8\u09BE\u09B0 \u099C\u09A8\u09CD\u09AF \u098F\u0995\u099F\u09BE \u0986\u09B8\u09A8 \u09B0\u09BE\u0996\u09BE \u0986\u099B\u09C7\u0964#Two families, one courtyard, one new story. A seat is waiting for you at the wedding of [groom] and [bride] on [date].",
  "birthday#\u09B8\u09C1\u09AA\u09BE\u09B0\u09B9\u09BF\u09B0\u09CB [\u09A8\u09BE\u09AE]-\u098F\u09B0 \u099C\u09A8\u09CD\u09AE\u09A6\u09BF\u09A8\u09C7 \u09B8\u09AC \u09AC\u09A8\u09CD\u09A7\u09C1\u09A6\u09C7\u09B0 \u09A1\u09BE\u0995 \u09AA\u09A1\u09BC\u09C7\u099B\u09C7! [\u09A4\u09BE\u09B0\u09BF\u0996], [\u09B8\u09AE\u09AF\u09BC], [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964 \u0996\u09C7\u09B2\u09BE \u09B9\u09AC\u09C7, \u0995\u09C7\u0995 \u09B9\u09AC\u09C7, \u0986\u09B0 \u09B9\u09AC\u09C7 \u0985\u09A8\u09C7\u0995 \u09B9\u0987\u099A\u0987\u0964#Calling all friends of superhero [name]! [date], [time], [venue]. There will be games, cake and plenty of noise.",
  "bou#\u09AC\u09BF\u09AF\u09BC\u09C7\u09B0 \u09AC\u09CD\u09AF\u09B8\u09CD\u09A4\u09A4\u09BE\u09AF\u09BC \u09A0\u09BF\u0995\u09AE\u09A4\u09CB \u0995\u09A5\u09BE \u09B9\u09AF\u09BC\u09A8\u09BF \u0985\u09A8\u09C7\u0995\u09C7\u09B0 \u09B8\u0999\u09CD\u0997\u09C7\u0964 \u09AC\u0989\u09AD\u09BE\u09A4\u09C7\u09B0 \u09A6\u09BF\u09A8, [\u09A4\u09BE\u09B0\u09BF\u0996], \u098F\u0995\u09B8\u0999\u09CD\u0997\u09C7 \u09AC\u09B8\u09C7 \u0996\u09BE\u09AC \u0986\u09B0 \u0997\u09B2\u09CD\u09AA \u0995\u09B0\u09AC\u0964 \u0986\u09B8\u09AC\u09C7\u09A8 \u0995\u09BF\u09A8\u09CD\u09A4\u09C1\u0964#In the rush of the wedding we could not talk to everyone properly. At the reception on [date] we will sit, eat and catch up. Do come.",
  "onno#\u099B\u09AF\u09BC \u09AE\u09BE\u09B8\u09C7\u09B0 [\u09A8\u09BE\u09AE] \u098F\u0996\u09A8 \u09AD\u09BE\u09A4 \u0996\u09C7\u09A4\u09C7 \u09B6\u09BF\u0996\u09AC\u09C7! [\u09A4\u09BE\u09B0\u09BF\u0996] \u09A6\u09C1\u09AA\u09C1\u09B0\u09C7 \u09AE\u09BE\u09AE\u09BE\u09B0 \u0995\u09CB\u09B2\u09C7 \u09AC\u09B8\u09C7 \u09AA\u09CD\u09B0\u09A5\u09AE \u09AA\u09BE\u09AF\u09BC\u09C7\u09B8\u0964 \u098F\u0987 \u09AE\u09BF\u09B7\u09CD\u099F\u09BF \u09AE\u09C1\u09B9\u09C2\u09B0\u09CD\u09A4\u09C7 \u0986\u09AA\u09A8\u09BE\u0995\u09C7 \u09AA\u09BE\u09B6\u09C7 \u099A\u09BE\u0987\u0964#Six-month-old [name] is ready for a first taste of payesh, sitting on uncle's lap at noon on [date]. We want you beside us for this sweet moment.",
  "wedding#\u0995\u09BE\u09B0\u09CD\u09A1 \u099B\u09CB\u099F, \u0995\u09BF\u09A8\u09CD\u09A4\u09C1 \u09A6\u09BE\u0993\u09AF\u09BC\u09BE\u09A4\u099F\u09BE \u0985\u09A8\u09C7\u0995 \u09AC\u09A1\u09BC \u09AE\u09A8 \u09A5\u09C7\u0995\u09C7\u0964 [\u09AC\u09B0] \u0993 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964 \u0986\u09AA\u09A8\u09BF \u098F\u09B2\u09C7 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u09A6\u09BF\u09A8\u099F\u09BE \u09B8\u09C1\u09A8\u09CD\u09A6\u09B0 \u09B9\u09AC\u09C7\u0964#The card is small, but the invitation comes from a full heart. [groom] and [bride] are getting married on [date] at [venue]. Your presence will make our day.",
  "anniv#\u09AC\u09BE\u09AC\u09BE-\u09AE\u09BE\u09AF\u09BC\u09C7\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7\u09B0 [\u09B8\u0982\u0996\u09CD\u09AF\u09BE] \u09AC\u099B\u09B0 \u09AA\u09C2\u09B0\u09CD\u09A3 \u09B9\u09B2\u09CB\u0964 \u0993\u0981\u09A6\u09C7\u09B0 \u09A8\u09BE \u099C\u09BE\u09A8\u09BF\u09AF\u09BC\u09C7 \u0986\u09AE\u09B0\u09BE \u098F\u0995\u099F\u09BE \u0986\u09AF\u09BC\u09CB\u099C\u09A8 \u0995\u09B0\u099B\u09BF\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09A0\u09BF\u0995 [\u09B8\u09AE\u09AF\u09BC] \u099A\u09B2\u09C7 \u0986\u09B8\u09AC\u09C7\u09A8, \u0986\u0997\u09C7 \u09A5\u09C7\u0995\u09C7 \u0995\u09BF\u099B\u09C1 \u09AC\u09B2\u09AC\u09C7\u09A8 \u09A8\u09BE!#Our parents complete [number] years of marriage, and we are planning a surprise. Please be there at [time] sharp on [date], and do not tell them!",
  "aqiqa#\u09A8\u09A4\u09C1\u09A8 \u0985\u09A4\u09BF\u09A5\u09BF\u09B0 \u09A8\u09BE\u09AE \u09B0\u09BE\u0996\u09BE \u09B9\u09AC\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996]\u0964 \u0986\u0995\u09BF\u0995\u09BE\u09B0 \u09A6\u09BE\u0993\u09AF\u09BC\u09BE\u09A4\u09C7 \u098F\u09B8\u09C7 \u09A8\u09BE\u09AE\u099F\u09BE \u09AA\u09CD\u09B0\u09A5\u09AE \u09B6\u09C1\u09A8\u09AC\u09C7\u09A8 \u0986\u09AA\u09A8\u09BE\u09B0\u09BE\u0987\u0964 \u09A6\u09C1\u09AA\u09C1\u09B0\u09C7\u09B0 \u0996\u09BE\u09AC\u09BE\u09B0 \u098F\u0995\u09B8\u0999\u09CD\u0997\u09C7 \u0996\u09BE\u09AC\u0964#We will announce our baby's name on [date]. Come to the Aqiqah and be the first to hear it. Lunch is on us.",
  "holud#\u0986\u09B2\u09AA\u09A8\u09BE \u0986\u0981\u0995\u09BE \u0989\u09A0\u09CB\u09A8\u09C7 \u09AC\u09B8\u09AC\u09C7 \u09B9\u09B2\u09C1\u09A6\u09C7\u09B0 \u0986\u09B8\u09B0\u0964 \u09AE\u09C7\u09B9\u09C7\u09A6\u09BF \u09B6\u09C1\u09B0\u09C1 \u09AC\u09BF\u0995\u09C7\u09B2 [\u09B8\u09AE\u09AF\u09BC], \u0997\u09BE\u09A8 \u09A4\u09BE\u09B0 \u09AA\u09B0\u09C7\u0964 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u099C\u09A8\u09CD\u09AF \u098F\u0995 \u099A\u09BF\u09AE\u099F\u09BF \u09B9\u09B2\u09C1\u09A6 \u0986\u09AA\u09A8\u09BE\u09B0 \u09B9\u09BE\u09A4 \u09A5\u09C7\u0995\u09C7\u0993 \u099A\u09BE\u0987\u0964#The Holud will sit in a courtyard painted with alpona. Mehendi begins at [time], music follows. We want a pinch of turmeric for [bride] from your hands too.",
  "wedding#\u09B8\u09AC\u09BE\u0987 \u09AC\u09B2\u09C7 \u09AC\u09BF\u09AF\u09BC\u09C7 \u09AE\u09BE\u09A8\u09C7 \u0985\u09A8\u09C7\u0995 \u0995\u09BE\u099C\u0964 \u0986\u09AE\u09B0\u09BE \u09AC\u09B2\u09BF, \u09AC\u09BF\u09AF\u09BC\u09C7 \u09AE\u09BE\u09A8\u09C7 \u0986\u09AA\u09A8\u09BE\u09A6\u09C7\u09B0 \u09B8\u0999\u09CD\u0997\u09C7 \u09A6\u09C7\u0996\u09BE \u09B9\u0993\u09AF\u09BC\u09BE\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u09B8\u09AE\u09AF\u09BC], [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964 \u0985\u09AA\u09C7\u0995\u09CD\u09B7\u09BE\u09AF\u09BC \u09A5\u09BE\u0995\u09AC\u0964#People say a wedding is a lot of work. We say it is a chance to see you all. [date], [time], [venue]. We will be waiting.",
  "birthday#\u098F\u0995 \u09AC\u099B\u09B0 \u0986\u0997\u09C7 \u098F\u0987 \u09A6\u09BF\u09A8\u09C7 [\u09A8\u09BE\u09AE] \u09AA\u09CD\u09B0\u09A5\u09AE \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u09A6\u09BF\u0995\u09C7 \u09A4\u09BE\u0995\u09BF\u09AF\u09BC\u09C7\u099B\u09BF\u09B2\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u0993\u09B0 \u09AA\u09CD\u09B0\u09A5\u09AE \u099C\u09A8\u09CD\u09AE\u09A6\u09BF\u09A8\u0964 \u0993\u09B0 \u09B9\u09BE\u09B8\u09BF\u099F\u09BE \u09A6\u09C7\u0996\u09A4\u09C7 \u099A\u09B2\u09C7 \u0986\u09B8\u09C1\u09A8\u0964#One year ago today, [name] looked at us for the first time. The first birthday is on [date]. Come and see that smile.",
  "bou#[\u09AC\u09B0] \u0993 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09AC\u0989\u09AD\u09BE\u09A4\u09C7 \u0986\u09AA\u09A8\u09BE\u09B0 \u09A8\u09BF\u09AE\u09A8\u09CD\u09A4\u09CD\u09B0\u09A3\u0964 \u09B6\u09C1\u0995\u09CD\u09B0\u09AC\u09BE\u09B0 \u09A6\u09C1\u09AA\u09C1\u09B0 [\u09B8\u09AE\u09AF\u09BC], [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964 \u0995\u09BE\u099A\u09CD\u099A\u09BF \u0997\u09B0\u09AE \u09A5\u09BE\u0995\u09A4\u09C7 \u09A5\u09BE\u0995\u09A4\u09C7 \u099A\u09B2\u09C7 \u0986\u09B8\u09AC\u09C7\u09A8\u0964#You are invited to the reception of [groom] and [bride]. Friday at [time], [venue]. Come while the kacchi is still hot.",
  "wedding#\u09B2\u09BE\u09B2 \u09B6\u09BE\u09A1\u09BC\u09BF, \u09B8\u09BE\u09A6\u09BE \u09B6\u09C7\u09B0\u0993\u09AF\u09BC\u09BE\u09A8\u09BF, \u0986\u09B0 \u0986\u09AA\u09A8\u09BE\u09A6\u09C7\u09B0 \u09A6\u09CB\u09AF\u09BC\u09BE\u0964 \u098F\u0987 \u09A4\u09BF\u09A8\u099F\u09BE \u09B9\u09B2\u09C7\u0987 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7 \u09B8\u09AE\u09CD\u09AA\u09C2\u09B0\u09CD\u09A3\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09A6\u09C7\u0996\u09BE \u09B9\u099A\u09CD\u099B\u09C7\u0964#A red saree, an ivory sherwani and your prayers. With these three, our wedding is complete. See you on [date].",
  "onno#\u09A0\u09BE\u0995\u09C1\u09B0\u09C7\u09B0 \u09AA\u09CD\u09B0\u09B8\u09BE\u09A6 \u0986\u09B0 \u0997\u09C1\u09B0\u09C1\u099C\u09A8\u09A6\u09C7\u09B0 \u0986\u09B6\u09C0\u09B0\u09CD\u09AC\u09BE\u09A6 \u09A8\u09BF\u09AF\u09BC\u09C7 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09B6\u09C1\u09AD \u0985\u09A8\u09CD\u09A8\u09AA\u09CD\u09B0\u09BE\u09B6\u09A8\u0964 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 [\u09A8\u09BE\u09AE]-\u0995\u09C7 \u0986\u09B6\u09C0\u09B0\u09CD\u09AC\u09BE\u09A6 \u0995\u09B0\u09A4\u09C7 \u09B8\u09AC\u09BE\u09A8\u09CD\u09A7\u09AC\u09C7 \u0986\u09B8\u09AC\u09C7\u09A8\u0964#With prasad and the blessings of our elders, we celebrate the Annaprashan of [name] on [date]. Please come with your loved ones and bless our child.",
  "anniv#\u09AA\u09CD\u09B0\u09A5\u09AE \u09AC\u09BF\u09AC\u09BE\u09B9\u09AC\u09BE\u09B0\u09CD\u09B7\u09BF\u0995\u09C0! \u098F\u0995 \u09AC\u099B\u09B0\u09C7 \u09B6\u09BF\u0996\u09C7\u099B\u09BF, \u09AD\u09BE\u09B2\u09CB\u09AC\u09BE\u09B8\u09BE \u09AE\u09BE\u09A8\u09C7 \u09B6\u09C7\u09B7 \u09B8\u09BF\u0999\u09BE\u09A1\u09BC\u09BE\u099F\u09BE \u099B\u09C7\u09A1\u09BC\u09C7 \u09A6\u09C7\u0993\u09AF\u09BC\u09BE\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09B8\u09A8\u09CD\u09A7\u09CD\u09AF\u09BE\u09AF\u09BC \u09B8\u09BF\u0999\u09BE\u09A1\u09BC\u09BE \u09A5\u09BE\u0995\u09AC\u09C7 \u09B8\u09AC\u09BE\u09B0 \u099C\u09A8\u09CD\u09AF\u0964#Our first anniversary! One year has taught us that love means giving away the last singara. On the evening of [date] there will be enough for everyone.",
  "holud#\u09A6\u09C1\u0987 \u09AC\u09BE\u09A1\u09BC\u09BF\u09B0 \u09B9\u09B2\u09C1\u09A6 \u098F\u09AC\u09BE\u09B0 \u098F\u0995 \u099B\u09BE\u09A6\u09C7\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09B0\u09BE\u09A4\u09C7 [\u09AC\u09B0] \u0986\u09B0 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09B9\u09B2\u09C1\u09A6 \u09B8\u09A8\u09CD\u09A7\u09CD\u09AF\u09BE\u0964 \u09A8\u09BE\u099A\u09C7\u09B0 \u09A6\u09B2 \u098F\u0996\u09A8\u09CB \u098F\u0995\u099C\u09A8 \u0995\u09AE, \u0986\u09AA\u09A8\u09BF \u0995\u09BF \u0986\u09B8\u099B\u09C7\u09A8?#Two Holuds under one roof this time. [groom] and [bride] celebrate together on the night of [date]. The dance group is one person short. Are you coming?",
  "birthday#\u09A1\u09BE\u0987\u09A8\u09CB\u09B8\u09B0, \u09B0\u0995\u09C7\u099F \u0986\u09B0 \u0985\u09A8\u09C7\u0995 \u09AC\u09C7\u09B2\u09C1\u09A8! [\u09A8\u09BE\u09AE]-\u098F\u09B0 \u099C\u09A8\u09CD\u09AE\u09A6\u09BF\u09A8\u09C7\u09B0 \u0986\u09B8\u09B0 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09AC\u09BF\u0995\u09C7\u09B2 [\u09B8\u09AE\u09AF\u09BC]\u0964 \u09AC\u09A1\u09BC\u09A6\u09C7\u09B0 \u099C\u09A8\u09CD\u09AF \u099A\u09BE \u09A5\u09BE\u0995\u09AC\u09C7\u0964#Dinosaurs, rockets and a lot of balloons! [name]'s birthday party is at [time] on [date]. There will be tea for the grown-ups.",
  "wedding#\u09A6\u09BE\u09A6\u09C1 \u09AC\u09B2\u09A4\u09C7\u09A8, \u09AD\u09BE\u09B2\u09CB \u0996\u09AC\u09B0 \u09A6\u09C7\u09B0\u09BF \u0995\u09B0\u09C7 \u09A6\u09BF\u09A4\u09C7 \u09A8\u09C7\u0987\u0964 \u09A4\u09BE\u0987 \u0986\u0997\u09C7\u09AD\u09BE\u0997\u09C7 \u099C\u09BE\u09A8\u09BE\u0987, [\u09A4\u09BE\u09B0\u09BF\u0996] \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 [\u0995\u09A8\u09C7]-\u098F\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7 [\u09AC\u09B0]-\u098F\u09B0 \u09B8\u0999\u09CD\u0997\u09C7\u0964 \u09A4\u09BE\u09B0\u09BF\u0996\u099F\u09BE \u0996\u09BE\u09B2\u09BF \u09B0\u09BE\u0996\u09AC\u09C7\u09A8\u0964#Grandpa used to say good news should never wait. So we are telling you early: our [bride] is marrying [groom] on [date]. Please keep the day free.",
  "aqiqa#\u0986\u09B2\u09CD\u09B2\u09BE\u09B9\u09B0 \u09B0\u09B9\u09AE\u09A4\u09C7 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u0995\u09A8\u09CD\u09AF\u09BE [\u09A8\u09BE\u09AE]-\u098F\u09B0 \u0986\u0995\u09BF\u0995\u09BE [\u09A4\u09BE\u09B0\u09BF\u0996] \u09AC\u09BE\u09A6 \u099C\u09CB\u09B9\u09B0\u0964 \u0986\u09AA\u09A8\u09BE\u09B0 \u09A6\u09CB\u09AF\u09BC\u09BE\u0987 \u0993\u09B0 \u09B8\u09AC\u099A\u09C7\u09AF\u09BC\u09C7 \u09AC\u09A1\u09BC \u0989\u09AA\u09B9\u09BE\u09B0\u0964#By the mercy of Allah, the Aqiqah of our daughter [name] will be held after Zuhr on [date]. Your prayers are the greatest gift for her.",
  "bou#\u09B6\u09B9\u09B0\u09C7\u09B0 \u09AC\u09A8\u09CD\u09A7\u09C1, \u0997\u09CD\u09B0\u09BE\u09AE\u09C7\u09B0 \u0986\u09A4\u09CD\u09AE\u09C0\u09AF\u09BC, \u0985\u09AB\u09BF\u09B8\u09C7\u09B0 \u09B8\u09B9\u0995\u09B0\u09CD\u09AE\u09C0, \u09B8\u09AC\u09BE\u0987\u0995\u09C7 \u098F\u0995\u09B8\u0999\u09CD\u0997\u09C7 \u09AA\u09BE\u0993\u09AF\u09BC\u09BE\u09B0 \u09A6\u09BF\u09A8 \u098F\u099F\u09BE\u0987\u0964 [\u09A4\u09BE\u09B0\u09BF\u0996] \u09AC\u0989\u09AD\u09BE\u09A4, [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964#Friends from the city, family from the village, colleagues from work: this is the day we get everyone together. Reception on [date], [venue].",
  "anniv#\u09AA\u0981\u099A\u09BF\u09B6 \u09AC\u099B\u09B0 \u0986\u0997\u09C7 \u09AF\u09BE\u0981\u09B0\u09BE \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u09AC\u09BF\u09AF\u09BC\u09C7\u09A4\u09C7 \u099B\u09BF\u09B2\u09C7\u09A8, \u09A4\u09BE\u0981\u09A6\u09C7\u09B0 \u0986\u09AC\u09BE\u09B0 \u098F\u0995\u09B8\u0999\u09CD\u0997\u09C7 \u09A6\u09C7\u0996\u09A4\u09C7 \u099A\u09BE\u0987\u0964 \u09B0\u099C\u09A4\u099C\u09AF\u09BC\u09A8\u09CD\u09A4\u09C0\u09B0 \u0986\u09AF\u09BC\u09CB\u099C\u09A8 [\u09A4\u09BE\u09B0\u09BF\u0996], [\u099C\u09BE\u09AF\u09BC\u0997\u09BE]\u0964#We want to see everyone who stood with us twenty-five years ago. Our silver jubilee is on [date], at [venue].",
  "wedding#\u0998\u09B0\u09CB\u09AF\u09BC\u09BE \u0986\u09AF\u09BC\u09CB\u099C\u09A8\u09C7, \u0995\u09BE\u099B\u09C7\u09B0 \u09AE\u09BE\u09A8\u09C1\u09B7\u09A6\u09C7\u09B0 \u09A8\u09BF\u09AF\u09BC\u09C7 \u0986\u09AE\u09BE\u09A6\u09C7\u09B0 \u0986\u0995\u09A6 [\u09A4\u09BE\u09B0\u09BF\u0996]\u0964 \u099B\u09CB\u099F \u09A4\u09BE\u09B2\u09BF\u0995\u09BE\u09AF\u09BC \u0986\u09AA\u09A8\u09BE\u09B0 \u09A8\u09BE\u09AE\u099F\u09BE \u09B8\u09AC\u09BE\u09B0 \u0986\u0997\u09C7 \u09B2\u09BF\u0996\u09C7\u099B\u09BF\u0964#Our Akd will be a small gathering of close people on [date]. It is a short list, and your name was the first one on it."
];
function row(i) {
  return ROWS[i].split("#");
}
__name(row, "row");
__name2(row, "row");
function dayNo(y, m, d) {
  return jdn(y, m, d) - jdn(2026, 12, 27);
}
__name(dayNo, "dayNo");
__name2(dayNo, "dayNo");
function pick(n, len) {
  let k = n % len;
  return k < 0 ? k + len : k;
}
__name(pick, "pick");
__name2(pick, "pick");
function todayRow(y, m, d) {
  return pick(dayNo(y, m, d), ROWS.length);
}
__name(todayRow, "todayRow");
__name2(todayRow, "todayRow");
function todayTpl(y, m, d) {
  let q = ["kham", "moyur", "dorja", "jamdani", "nodi", "rickshaw"];
  return q[pick(dayNo(y, m, d), 6)];
}
__name(todayTpl, "todayTpl");
__name2(todayTpl, "todayTpl");
function todayPal(y, m, d) {
  return pick(dayNo(y, m, d) * 3, 4);
}
__name(todayPal, "todayPal");
__name2(todayPal, "todayPal");
var M = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
var B = ["\u099C\u09BE\u09A8\u09C1\u09AF\u09BC\u09BE\u09B0\u09BF", "\u09AB\u09C7\u09AC\u09CD\u09B0\u09C1\u09AF\u09BC\u09BE\u09B0\u09BF", "\u09AE\u09BE\u09B0\u09CD\u099A", "\u098F\u09AA\u09CD\u09B0\u09BF\u09B2", "\u09AE\u09C7", "\u099C\u09C1\u09A8", "\u099C\u09C1\u09B2\u09BE\u0987", "\u0986\u0997\u09B8\u09CD\u099F", "\u09B8\u09C7\u09AA\u09CD\u099F\u09C7\u09AE\u09CD\u09AC\u09B0", "\u0985\u0995\u09CD\u099F\u09CB\u09AC\u09B0", "\u09A8\u09AD\u09C7\u09AE\u09CD\u09AC\u09B0", "\u09A1\u09BF\u09B8\u09C7\u09AE\u09CD\u09AC\u09B0"];
async function today(D, d = dhaka()) {
  const mine = D ? (await D.prepare("SELECT occ,bn,en FROM words ORDER BY id").all()).results : [], n = ROWS.length + mine.length, k = jdn(...d) - jdn(2026, 12, 27);
  let r;
  if (!mine.length) r = row(todayRow(...d));
  else {
    const i = (k % n + n) % n;
    r = i < ROWS.length ? row(i) : [mine[i - ROWS.length].occ, mine[i - ROWS.length].bn, mine[i - ROWS.length].en || mine[i - ROWS.length].bn];
  }
  const fri = [];
  for (let i = 1; fri.length < 6; i++) {
    const q = new Date(Date.UTC(d[0], d[1] - 1, d[2] + i));
    if (q.getUTCDay() === 5) {
      const y = q.getUTCFullYear(), m = q.getUTCMonth(), dd = q.getUTCDate();
      fri.push({ bn: `${bn("" + dd)} ${B[m]} ${bn("" + y)}`, en: `${dd} ${M[m]} ${y}`, bd: bangla(y, m + 1, dd), days: i });
    }
  }
  return { occ: r[0], bn: r[1], en: r[2], tpl: todayTpl(...d), pal: todayPal(...d), dbn: `${bn("" + d[2])} ${B[d[1] - 1]} ${bn("" + d[0])}, ${bangla(...d)}`, den: `${d[2]} ${M[d[1] - 1]} ${d[0]}`, fri, mine };
}
__name(today, "today");
__name2(today, "today");
async function onRequestGet({ env: env2 }) {
  const D = await db(env2), s = await settings(D), t = await today(D);
  delete s.GSC;
  delete s.PIXEL_ID;
  return json({ ...s, DAY: { bn: t.bn, en: t.en, tpl: t.tpl, pal: t.pal } }, 200, { "cache-control": "public, max-age=300" });
}
__name(onRequestGet, "onRequestGet");
__name2(onRequestGet, "onRequestGet");
var pages_default = { pages: [["/", "/en/", 1], ["/dawater-lekha", "/en/invitation-wording", 1], ["/akikar-dawat", "/en/aqiqah-invitation", 0], ["/bibaho-barshiki-dawat", "/en/anniversary-invitation", 0], ["/biyer-dawat-card", "/en/wedding-invitation-video", 0], ["/boubhat-dawat", "/en/reception-invitation", 0], ["/gaye-holud-dawat", "/en/gaye-holud-invitation", 0], ["/jonmodiner-dawat-card", "/en/birthday-invitation-video", 0], ["/onnoprashon-dawat", "/en/annaprashan-invitation", 0], ["/privacy", "/en/privacy", 0]], built: "2026-12-27" };
function onRequestGet2({ request }) {
  const o = new URL(request.url).origin, d = iso(dhaka()), x = /* @__PURE__ */ __name2((p) => o + p, "x");
  const b = pages_default.pages.flatMap(([a, e, day]) => [a, e].map((u) => `<url><loc>${x(u)}</loc><lastmod>${day ? d : pages_default.built}</lastmod><xhtml:link rel="alternate" hreflang="bn" href="${x(a)}"/><xhtml:link rel="alternate" hreflang="en" href="${x(e)}"/><xhtml:link rel="alternate" hreflang="x-default" href="${x(a)}"/></url>`)).join("\n");
  return new Response(`<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9" xmlns:xhtml="http://www.w3.org/1999/xhtml">
${b}
</urlset>`, { headers: { "content-type": "application/xml; charset=utf-8", "cache-control": "public, max-age=3600" } });
}
__name(onRequestGet2, "onRequestGet2");
__name2(onRequestGet2, "onRequestGet");
var esc = /* @__PURE__ */ __name2((s) => String(s).replace(/[&<>"]/g, (c) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;" })[c]), "esc");
async function onRequest2(c) {
  const { request, env: env2, next } = c, u = new URL(request.url), p = u.pathname;
  const res = await next();
  if (request.method !== "GET" || p.startsWith("/api/") || p.startsWith("/admin") || !/text\/html/.test(res.headers.get("content-type") || "") || res.status !== 200) return res;
  try {
    const D = await db(env2), s = await settings(D), en = p === "/en" || p.startsWith("/en/"), g = s.GSC;
    delete s.GSC;
    if (D && !/bot|crawl|spider|slurp|preview|facebookexternalhit/i.test(request.headers.get("user-agent") || "")) c.waitUntil(D.prepare("INSERT INTO stats(day,path,n) VALUES(?,?,1) ON CONFLICT(day,path) DO UPDATE SET n=n+1").bind(iso(dhaka()), p.length > 60 ? "/other" : p).run().catch(() => {
    }));
    let t;
    const T = /* @__PURE__ */ __name2(async () => t ||= await today(D), "T");
    const r = new HTMLRewriter().on("head", { element(e) {
      if (g) e.append(`<meta name="google-site-verification" content="${esc(g)}">`, { html: true });
      e.append("<script>window.SITE=" + JSON.stringify(s).replace(/</g, "\\u003c") + "<\/script>", { html: true });
    } }).on("#offer", { element(e) {
      const m = en ? s.OFFER_EN : s.OFFER;
      if (m) {
        e.removeAttribute("hidden");
        e.setInnerContent(m);
      }
    } }).on("[data-bd]", { async element(e) {
      const q = await T();
      e.setInnerContent(en ? q.den : q.dbn);
    } }).on("[data-day]", { async element(e) {
      const q = await T();
      e.setInnerContent(en ? q.en : q.bn);
    } }).on("[data-fri]", { async element(e) {
      const q = await T();
      e.setInnerContent(q.fri.map((f) => en ? `<li>${f.en}<b>in ${f.days} days</b></li>` : `<li>${f.bn}<b>${f.bd}</b></li>`).join(""), { html: true });
    } }).on("#more", { async element(e) {
      const q = await T(), l = q.mine.filter((x) => en ? x.en : x.bn);
      if (l.length) {
        e.removeAttribute("hidden");
        e.setInnerContent(`<div class="w"><h2>${en ? "New additions" : "\u09A8\u09A4\u09C1\u09A8 \u09AF\u09CB\u0997 \u09B9\u0993\u09AF\u09BC\u09BE \u09B2\u09C7\u0996\u09BE"}</h2><div class="wl">` + l.reverse().map((x) => `<div><p>${esc(en ? x.en : x.bn)}</p><button class="btn line" data-copy>${en ? "Copy the wording" : "\u09B2\u09C7\u0996\u09BE\u099F\u09BE \u0995\u09AA\u09BF"}</button></div>`).join("") + "</div></div>", { html: true });
      }
    } }).transform(res);
    const h = new Headers(r.headers);
    h.set("cache-control", "public, max-age=0, must-revalidate");
    h.delete("etag");
    return new Response(r.body, { status: 200, headers: h });
  } catch (e) {
    console.error("middleware", e);
    return res;
  }
}
__name(onRequest2, "onRequest2");
__name2(onRequest2, "onRequest");
var routes = [
  {
    routePath: "/api/admin/:path*",
    mountPath: "/api/admin",
    method: "",
    middlewares: [],
    modules: [onRequest]
  },
  {
    routePath: "/api/code",
    mountPath: "/api",
    method: "POST",
    middlewares: [],
    modules: [onRequestPost]
  },
  {
    routePath: "/api/order",
    mountPath: "/api",
    method: "POST",
    middlewares: [],
    modules: [onRequestPost2]
  },
  {
    routePath: "/api/site",
    mountPath: "/api",
    method: "GET",
    middlewares: [],
    modules: [onRequestGet]
  },
  {
    routePath: "/sitemap.xml",
    mountPath: "/",
    method: "GET",
    middlewares: [],
    modules: [onRequestGet2]
  },
  {
    routePath: "/",
    mountPath: "/",
    method: "",
    middlewares: [onRequest2],
    modules: []
  }
];
function lexer(str) {
  var tokens = [];
  var i = 0;
  while (i < str.length) {
    var char = str[i];
    if (char === "*" || char === "+" || char === "?") {
      tokens.push({ type: "MODIFIER", index: i, value: str[i++] });
      continue;
    }
    if (char === "\\") {
      tokens.push({ type: "ESCAPED_CHAR", index: i++, value: str[i++] });
      continue;
    }
    if (char === "{") {
      tokens.push({ type: "OPEN", index: i, value: str[i++] });
      continue;
    }
    if (char === "}") {
      tokens.push({ type: "CLOSE", index: i, value: str[i++] });
      continue;
    }
    if (char === ":") {
      var name = "";
      var j = i + 1;
      while (j < str.length) {
        var code = str.charCodeAt(j);
        if (
          // `0-9`
          code >= 48 && code <= 57 || // `A-Z`
          code >= 65 && code <= 90 || // `a-z`
          code >= 97 && code <= 122 || // `_`
          code === 95
        ) {
          name += str[j++];
          continue;
        }
        break;
      }
      if (!name)
        throw new TypeError("Missing parameter name at ".concat(i));
      tokens.push({ type: "NAME", index: i, value: name });
      i = j;
      continue;
    }
    if (char === "(") {
      var count3 = 1;
      var pattern = "";
      var j = i + 1;
      if (str[j] === "?") {
        throw new TypeError('Pattern cannot start with "?" at '.concat(j));
      }
      while (j < str.length) {
        if (str[j] === "\\") {
          pattern += str[j++] + str[j++];
          continue;
        }
        if (str[j] === ")") {
          count3--;
          if (count3 === 0) {
            j++;
            break;
          }
        } else if (str[j] === "(") {
          count3++;
          if (str[j + 1] !== "?") {
            throw new TypeError("Capturing groups are not allowed at ".concat(j));
          }
        }
        pattern += str[j++];
      }
      if (count3)
        throw new TypeError("Unbalanced pattern at ".concat(i));
      if (!pattern)
        throw new TypeError("Missing pattern at ".concat(i));
      tokens.push({ type: "PATTERN", index: i, value: pattern });
      i = j;
      continue;
    }
    tokens.push({ type: "CHAR", index: i, value: str[i++] });
  }
  tokens.push({ type: "END", index: i, value: "" });
  return tokens;
}
__name(lexer, "lexer");
__name2(lexer, "lexer");
function parse(str, options) {
  if (options === void 0) {
    options = {};
  }
  var tokens = lexer(str);
  var _a = options.prefixes, prefixes = _a === void 0 ? "./" : _a, _b = options.delimiter, delimiter = _b === void 0 ? "/#?" : _b;
  var result = [];
  var key = 0;
  var i = 0;
  var path = "";
  var tryConsume = /* @__PURE__ */ __name2(function(type) {
    if (i < tokens.length && tokens[i].type === type)
      return tokens[i++].value;
  }, "tryConsume");
  var mustConsume = /* @__PURE__ */ __name2(function(type) {
    var value2 = tryConsume(type);
    if (value2 !== void 0)
      return value2;
    var _a2 = tokens[i], nextType = _a2.type, index = _a2.index;
    throw new TypeError("Unexpected ".concat(nextType, " at ").concat(index, ", expected ").concat(type));
  }, "mustConsume");
  var consumeText = /* @__PURE__ */ __name2(function() {
    var result2 = "";
    var value2;
    while (value2 = tryConsume("CHAR") || tryConsume("ESCAPED_CHAR")) {
      result2 += value2;
    }
    return result2;
  }, "consumeText");
  var isSafe = /* @__PURE__ */ __name2(function(value2) {
    for (var _i = 0, delimiter_1 = delimiter; _i < delimiter_1.length; _i++) {
      var char2 = delimiter_1[_i];
      if (value2.indexOf(char2) > -1)
        return true;
    }
    return false;
  }, "isSafe");
  var safePattern = /* @__PURE__ */ __name2(function(prefix2) {
    var prev = result[result.length - 1];
    var prevText = prefix2 || (prev && typeof prev === "string" ? prev : "");
    if (prev && !prevText) {
      throw new TypeError('Must have text between two parameters, missing text after "'.concat(prev.name, '"'));
    }
    if (!prevText || isSafe(prevText))
      return "[^".concat(escapeString(delimiter), "]+?");
    return "(?:(?!".concat(escapeString(prevText), ")[^").concat(escapeString(delimiter), "])+?");
  }, "safePattern");
  while (i < tokens.length) {
    var char = tryConsume("CHAR");
    var name = tryConsume("NAME");
    var pattern = tryConsume("PATTERN");
    if (name || pattern) {
      var prefix = char || "";
      if (prefixes.indexOf(prefix) === -1) {
        path += prefix;
        prefix = "";
      }
      if (path) {
        result.push(path);
        path = "";
      }
      result.push({
        name: name || key++,
        prefix,
        suffix: "",
        pattern: pattern || safePattern(prefix),
        modifier: tryConsume("MODIFIER") || ""
      });
      continue;
    }
    var value = char || tryConsume("ESCAPED_CHAR");
    if (value) {
      path += value;
      continue;
    }
    if (path) {
      result.push(path);
      path = "";
    }
    var open = tryConsume("OPEN");
    if (open) {
      var prefix = consumeText();
      var name_1 = tryConsume("NAME") || "";
      var pattern_1 = tryConsume("PATTERN") || "";
      var suffix = consumeText();
      mustConsume("CLOSE");
      result.push({
        name: name_1 || (pattern_1 ? key++ : ""),
        pattern: name_1 && !pattern_1 ? safePattern(prefix) : pattern_1,
        prefix,
        suffix,
        modifier: tryConsume("MODIFIER") || ""
      });
      continue;
    }
    mustConsume("END");
  }
  return result;
}
__name(parse, "parse");
__name2(parse, "parse");
function match(str, options) {
  var keys = [];
  var re = pathToRegexp(str, keys, options);
  return regexpToFunction(re, keys, options);
}
__name(match, "match");
__name2(match, "match");
function regexpToFunction(re, keys, options) {
  if (options === void 0) {
    options = {};
  }
  var _a = options.decode, decode = _a === void 0 ? function(x) {
    return x;
  } : _a;
  return function(pathname) {
    var m = re.exec(pathname);
    if (!m)
      return false;
    var path = m[0], index = m.index;
    var params = /* @__PURE__ */ Object.create(null);
    var _loop_1 = /* @__PURE__ */ __name2(function(i2) {
      if (m[i2] === void 0)
        return "continue";
      var key = keys[i2 - 1];
      if (key.modifier === "*" || key.modifier === "+") {
        params[key.name] = m[i2].split(key.prefix + key.suffix).map(function(value) {
          return decode(value, key);
        });
      } else {
        params[key.name] = decode(m[i2], key);
      }
    }, "_loop_1");
    for (var i = 1; i < m.length; i++) {
      _loop_1(i);
    }
    return { path, index, params };
  };
}
__name(regexpToFunction, "regexpToFunction");
__name2(regexpToFunction, "regexpToFunction");
function escapeString(str) {
  return str.replace(/([.+*?=^!:${}()[\]|/\\])/g, "\\$1");
}
__name(escapeString, "escapeString");
__name2(escapeString, "escapeString");
function flags(options) {
  return options && options.sensitive ? "" : "i";
}
__name(flags, "flags");
__name2(flags, "flags");
function regexpToRegexp(path, keys) {
  if (!keys)
    return path;
  var groupsRegex = /\((?:\?<(.*?)>)?(?!\?)/g;
  var index = 0;
  var execResult = groupsRegex.exec(path.source);
  while (execResult) {
    keys.push({
      // Use parenthesized substring match if available, index otherwise
      name: execResult[1] || index++,
      prefix: "",
      suffix: "",
      modifier: "",
      pattern: ""
    });
    execResult = groupsRegex.exec(path.source);
  }
  return path;
}
__name(regexpToRegexp, "regexpToRegexp");
__name2(regexpToRegexp, "regexpToRegexp");
function arrayToRegexp(paths, keys, options) {
  var parts = paths.map(function(path) {
    return pathToRegexp(path, keys, options).source;
  });
  return new RegExp("(?:".concat(parts.join("|"), ")"), flags(options));
}
__name(arrayToRegexp, "arrayToRegexp");
__name2(arrayToRegexp, "arrayToRegexp");
function stringToRegexp(path, keys, options) {
  return tokensToRegexp(parse(path, options), keys, options);
}
__name(stringToRegexp, "stringToRegexp");
__name2(stringToRegexp, "stringToRegexp");
function tokensToRegexp(tokens, keys, options) {
  if (options === void 0) {
    options = {};
  }
  var _a = options.strict, strict = _a === void 0 ? false : _a, _b = options.start, start = _b === void 0 ? true : _b, _c = options.end, end = _c === void 0 ? true : _c, _d = options.encode, encode = _d === void 0 ? function(x) {
    return x;
  } : _d, _e = options.delimiter, delimiter = _e === void 0 ? "/#?" : _e, _f = options.endsWith, endsWith = _f === void 0 ? "" : _f;
  var endsWithRe = "[".concat(escapeString(endsWith), "]|$");
  var delimiterRe = "[".concat(escapeString(delimiter), "]");
  var route = start ? "^" : "";
  for (var _i = 0, tokens_1 = tokens; _i < tokens_1.length; _i++) {
    var token2 = tokens_1[_i];
    if (typeof token2 === "string") {
      route += escapeString(encode(token2));
    } else {
      var prefix = escapeString(encode(token2.prefix));
      var suffix = escapeString(encode(token2.suffix));
      if (token2.pattern) {
        if (keys)
          keys.push(token2);
        if (prefix || suffix) {
          if (token2.modifier === "+" || token2.modifier === "*") {
            var mod = token2.modifier === "*" ? "?" : "";
            route += "(?:".concat(prefix, "((?:").concat(token2.pattern, ")(?:").concat(suffix).concat(prefix, "(?:").concat(token2.pattern, "))*)").concat(suffix, ")").concat(mod);
          } else {
            route += "(?:".concat(prefix, "(").concat(token2.pattern, ")").concat(suffix, ")").concat(token2.modifier);
          }
        } else {
          if (token2.modifier === "+" || token2.modifier === "*") {
            throw new TypeError('Can not repeat "'.concat(token2.name, '" without a prefix and suffix'));
          }
          route += "(".concat(token2.pattern, ")").concat(token2.modifier);
        }
      } else {
        route += "(?:".concat(prefix).concat(suffix, ")").concat(token2.modifier);
      }
    }
  }
  if (end) {
    if (!strict)
      route += "".concat(delimiterRe, "?");
    route += !options.endsWith ? "$" : "(?=".concat(endsWithRe, ")");
  } else {
    var endToken = tokens[tokens.length - 1];
    var isEndDelimited = typeof endToken === "string" ? delimiterRe.indexOf(endToken[endToken.length - 1]) > -1 : endToken === void 0;
    if (!strict) {
      route += "(?:".concat(delimiterRe, "(?=").concat(endsWithRe, "))?");
    }
    if (!isEndDelimited) {
      route += "(?=".concat(delimiterRe, "|").concat(endsWithRe, ")");
    }
  }
  return new RegExp(route, flags(options));
}
__name(tokensToRegexp, "tokensToRegexp");
__name2(tokensToRegexp, "tokensToRegexp");
function pathToRegexp(path, keys, options) {
  if (path instanceof RegExp)
    return regexpToRegexp(path, keys);
  if (Array.isArray(path))
    return arrayToRegexp(path, keys, options);
  return stringToRegexp(path, keys, options);
}
__name(pathToRegexp, "pathToRegexp");
__name2(pathToRegexp, "pathToRegexp");
var escapeRegex = /[.+?^${}()|[\]\\]/g;
function getOriginalPathPrefix(requestPath, normalizedPrefix) {
  let end = 0;
  for (let index = 0; index < normalizedPrefix.length; index++) {
    end++;
    if (normalizedPrefix[index] === "/") {
      while (requestPath[end] === "/") {
        end++;
      }
    }
  }
  return requestPath.slice(0, end);
}
__name(getOriginalPathPrefix, "getOriginalPathPrefix");
__name2(getOriginalPathPrefix, "getOriginalPathPrefix");
function* executeRequest(request) {
  const requestPath = new URL(request.url).pathname;
  const normalizedRequestPath = requestPath.replace(/\/+/g, "/");
  for (const route of [...routes].reverse()) {
    if (route.method && route.method !== request.method) {
      continue;
    }
    const routeMatcher = match(route.routePath.replace(escapeRegex, "\\$&"), {
      end: false
    });
    const mountMatcher = match(route.mountPath.replace(escapeRegex, "\\$&"), {
      end: false
    });
    const matchResult = routeMatcher(requestPath) || routeMatcher(normalizedRequestPath);
    const originalMountMatch = mountMatcher(requestPath);
    const mountMatchResult = originalMountMatch || mountMatcher(normalizedRequestPath);
    if (matchResult && mountMatchResult) {
      const path = originalMountMatch ? originalMountMatch.path : getOriginalPathPrefix(requestPath, mountMatchResult.path);
      for (const handler of route.middlewares.flat()) {
        yield {
          handler,
          params: matchResult.params,
          path
        };
      }
    }
  }
  for (const route of routes) {
    if (route.method && route.method !== request.method) {
      continue;
    }
    const routeMatcher = match(route.routePath.replace(escapeRegex, "\\$&"), {
      end: true
    });
    const mountMatcher = match(route.mountPath.replace(escapeRegex, "\\$&"), {
      end: false
    });
    const matchResult = routeMatcher(requestPath);
    const mountMatchResult = mountMatcher(requestPath);
    if (matchResult && mountMatchResult && route.modules.length) {
      for (const handler of route.modules.flat()) {
        yield {
          handler,
          params: matchResult.params,
          path: matchResult.path
        };
      }
      break;
    }
  }
}
__name(executeRequest, "executeRequest");
__name2(executeRequest, "executeRequest");
var pages_template_worker_default = {
  async fetch(originalRequest, env2, workerContext) {
    let request = originalRequest;
    const handlerIterator = executeRequest(request);
    let data = {};
    let isFailOpen = false;
    const next = /* @__PURE__ */ __name2(async (input, init) => {
      if (input !== void 0) {
        let url = input;
        if (typeof input === "string") {
          url = new URL(input, request.url).toString();
        }
        request = new Request(url, init);
      }
      const result = handlerIterator.next();
      if (result.done === false) {
        const { handler, params, path } = result.value;
        const context2 = {
          request: new Request(request.clone()),
          functionPath: path,
          next,
          params,
          get data() {
            return data;
          },
          set data(value) {
            if (typeof value !== "object" || value === null) {
              throw new Error("context.data must be an object");
            }
            data = value;
          },
          env: env2,
          waitUntil: workerContext.waitUntil.bind(workerContext),
          passThroughOnException: /* @__PURE__ */ __name2(() => {
            isFailOpen = true;
          }, "passThroughOnException")
        };
        const response = await handler(context2);
        if (!(response instanceof Response)) {
          throw new Error("Your Pages function should return a Response");
        }
        return cloneResponse(response);
      } else if ("ASSETS") {
        const response = await env2["ASSETS"].fetch(request);
        return cloneResponse(response);
      } else {
        const response = await fetch(request);
        return cloneResponse(response);
      }
    }, "next");
    try {
      return await next();
    } catch (error3) {
      if (isFailOpen) {
        const response = await env2["ASSETS"].fetch(request);
        return cloneResponse(response);
      }
      throw error3;
    }
  }
};
var cloneResponse = /* @__PURE__ */ __name2((response) => (
  // https://fetch.spec.whatwg.org/#null-body-status
  new Response(
    [101, 204, 205, 304].includes(response.status) ? null : response.body,
    response
  )
), "cloneResponse");
var drainBody = /* @__PURE__ */ __name2(async (request, env2, _ctx, middlewareCtx) => {
  try {
    return await middlewareCtx.next(request, env2);
  } finally {
    try {
      if (request.body !== null && !request.bodyUsed) {
        const reader = request.body.getReader();
        while (!(await reader.read()).done) {
        }
      }
    } catch (e) {
      console.error("Failed to drain the unused request body.", e);
    }
  }
}, "drainBody");
var middleware_ensure_req_body_drained_default = drainBody;
function reduceError(e) {
  return {
    name: e?.name,
    message: e?.message ?? String(e),
    stack: e?.stack,
    cause: e?.cause === void 0 ? void 0 : reduceError(e.cause)
  };
}
__name(reduceError, "reduceError");
__name2(reduceError, "reduceError");
var jsonError = /* @__PURE__ */ __name2(async (request, env2, _ctx, middlewareCtx) => {
  try {
    return await middlewareCtx.next(request, env2);
  } catch (e) {
    const error3 = reduceError(e);
    const body2 = JSON.stringify(error3);
    const headers = {
      "Content-Type": "application/json",
      "MF-Experimental-Error-Stack": "true"
    };
    const encoded = encodeURIComponent(body2);
    if (encoded.length <= 8192) {
      headers["MF-Experimental-Error-Stack-Payload"] = encoded;
    }
    return new Response(body2, { status: 500, headers });
  }
}, "jsonError");
var middleware_miniflare3_json_error_default = jsonError;
var __INTERNAL_WRANGLER_MIDDLEWARE__ = [
  middleware_ensure_req_body_drained_default,
  middleware_miniflare3_json_error_default
];
var middleware_insertion_facade_default = pages_template_worker_default;
var __facade_middleware__ = [];
function __facade_register__(...args) {
  __facade_middleware__.push(...args.flat());
}
__name(__facade_register__, "__facade_register__");
__name2(__facade_register__, "__facade_register__");
function __facade_invokeChain__(request, env2, ctx, dispatch, middlewareChain) {
  const [head, ...tail] = middlewareChain;
  const middlewareCtx = {
    dispatch,
    next(newRequest, newEnv) {
      return __facade_invokeChain__(newRequest, newEnv, ctx, dispatch, tail);
    }
  };
  return head(request, env2, ctx, middlewareCtx);
}
__name(__facade_invokeChain__, "__facade_invokeChain__");
__name2(__facade_invokeChain__, "__facade_invokeChain__");
function __facade_invoke__(request, env2, ctx, dispatch, finalMiddleware) {
  return __facade_invokeChain__(request, env2, ctx, dispatch, [
    ...__facade_middleware__,
    finalMiddleware
  ]);
}
__name(__facade_invoke__, "__facade_invoke__");
__name2(__facade_invoke__, "__facade_invoke__");
var __Facade_ScheduledController__ = class ___Facade_ScheduledController__ {
  static {
    __name(this, "___Facade_ScheduledController__");
  }
  constructor(scheduledTime, cron, noRetry) {
    this.scheduledTime = scheduledTime;
    this.cron = cron;
    this.#noRetry = noRetry;
  }
  scheduledTime;
  cron;
  static {
    __name2(this, "__Facade_ScheduledController__");
  }
  #noRetry;
  noRetry() {
    if (!(this instanceof ___Facade_ScheduledController__)) {
      throw new TypeError("Illegal invocation");
    }
    this.#noRetry();
  }
};
function wrapExportedHandler(worker) {
  if (__INTERNAL_WRANGLER_MIDDLEWARE__ === void 0 || __INTERNAL_WRANGLER_MIDDLEWARE__.length === 0) {
    return worker;
  }
  for (const middleware of __INTERNAL_WRANGLER_MIDDLEWARE__) {
    __facade_register__(middleware);
  }
  const fetchDispatcher = /* @__PURE__ */ __name2(function(request, env2, ctx) {
    if (worker.fetch === void 0) {
      throw new Error("Handler does not export a fetch() function.");
    }
    return worker.fetch(request, env2, ctx);
  }, "fetchDispatcher");
  return {
    ...worker,
    fetch(request, env2, ctx) {
      const dispatcher = /* @__PURE__ */ __name2(function(type, init) {
        if (type === "scheduled" && worker.scheduled !== void 0) {
          const controller = new __Facade_ScheduledController__(
            Date.now(),
            init.cron ?? "",
            () => {
            }
          );
          return worker.scheduled(controller, env2, ctx);
        }
      }, "dispatcher");
      return __facade_invoke__(request, env2, ctx, dispatcher, fetchDispatcher);
    }
  };
}
__name(wrapExportedHandler, "wrapExportedHandler");
__name2(wrapExportedHandler, "wrapExportedHandler");
function wrapWorkerEntrypoint(klass) {
  if (__INTERNAL_WRANGLER_MIDDLEWARE__ === void 0 || __INTERNAL_WRANGLER_MIDDLEWARE__.length === 0) {
    return klass;
  }
  for (const middleware of __INTERNAL_WRANGLER_MIDDLEWARE__) {
    __facade_register__(middleware);
  }
  return class extends klass {
    #fetchDispatcher = /* @__PURE__ */ __name2((request, env2, ctx) => {
      this.env = env2;
      this.ctx = ctx;
      if (super.fetch === void 0) {
        throw new Error("Entrypoint class does not define a fetch() function.");
      }
      return super.fetch(request);
    }, "#fetchDispatcher");
    #dispatcher = /* @__PURE__ */ __name2((type, init) => {
      if (type === "scheduled" && super.scheduled !== void 0) {
        const controller = new __Facade_ScheduledController__(
          Date.now(),
          init.cron ?? "",
          () => {
          }
        );
        return super.scheduled(controller);
      }
    }, "#dispatcher");
    fetch(request) {
      return __facade_invoke__(
        request,
        this.env,
        this.ctx,
        this.#dispatcher,
        this.#fetchDispatcher
      );
    }
  };
}
__name(wrapWorkerEntrypoint, "wrapWorkerEntrypoint");
__name2(wrapWorkerEntrypoint, "wrapWorkerEntrypoint");
var WRAPPED_ENTRY;
if (typeof middleware_insertion_facade_default === "object") {
  WRAPPED_ENTRY = wrapExportedHandler(middleware_insertion_facade_default);
} else if (typeof middleware_insertion_facade_default === "function") {
  WRAPPED_ENTRY = wrapWorkerEntrypoint(middleware_insertion_facade_default);
}
var middleware_loader_entry_default = WRAPPED_ENTRY;

// ../work/node_modules/wrangler/templates/pages-dev-util.ts
function isRoutingRuleMatch(pathname, routingRule) {
  if (!pathname) {
    throw new Error("Pathname is undefined.");
  }
  if (!routingRule) {
    throw new Error("Routing rule is undefined.");
  }
  const ruleRegExp = transformRoutingRuleToRegExp(routingRule);
  return pathname.match(ruleRegExp) !== null;
}
__name(isRoutingRuleMatch, "isRoutingRuleMatch");
function transformRoutingRuleToRegExp(rule) {
  let transformedRule;
  if (rule === "/" || rule === "/*") {
    transformedRule = rule;
  } else if (rule.endsWith("/*")) {
    transformedRule = `${rule.substring(0, rule.length - 2)}(/*)?`;
  } else if (rule.endsWith("/")) {
    transformedRule = `${rule.substring(0, rule.length - 1)}(/)?`;
  } else if (rule.endsWith("*")) {
    transformedRule = rule;
  } else {
    transformedRule = `${rule}(/)?`;
  }
  transformedRule = `^${transformedRule.replaceAll(/\./g, "\\.").replaceAll(/\*/g, ".*")}$`;
  return new RegExp(transformedRule);
}
__name(transformRoutingRuleToRegExp, "transformRoutingRuleToRegExp");

// .wrangler/tmp/pages-c2Zt1j/5l08jw2dhmn.js
var define_ROUTES_default = { version: 1, include: ["/*"], exclude: ["/fonts/*", "/img/*", "/engine.js", "/draw.js", "/studio.js", "/home.js", "/land.js", "/page.js", "/day.js", "/lux.js", "/tr.js", "/config.js", "/admin.js", "/mp4-muxer.min.js", "/style.css", "/fonts.css", "/logo.png", "/icon.png", "/og.jpg"] };
var routes2 = define_ROUTES_default;
var pages_dev_pipeline_default = {
  fetch(request, env2, context2) {
    const { pathname } = new URL(request.url);
    for (const exclude of routes2.exclude) {
      if (isRoutingRuleMatch(pathname, exclude)) {
        return env2.ASSETS.fetch(request);
      }
    }
    for (const include of routes2.include) {
      if (isRoutingRuleMatch(pathname, include)) {
        const workerAsHandler = middleware_loader_entry_default;
        if (workerAsHandler.fetch === void 0) {
          throw new TypeError("Entry point missing `fetch` handler");
        }
        return workerAsHandler.fetch(request, env2, context2);
      }
    }
    return env2.ASSETS.fetch(request);
  }
};

// ../work/node_modules/wrangler/templates/middleware/middleware-ensure-req-body-drained.ts
var drainBody2 = /* @__PURE__ */ __name(async (request, env2, _ctx, middlewareCtx) => {
  try {
    return await middlewareCtx.next(request, env2);
  } finally {
    try {
      if (request.body !== null && !request.bodyUsed) {
        const reader = request.body.getReader();
        while (!(await reader.read()).done) {
        }
      }
    } catch (e) {
      console.error("Failed to drain the unused request body.", e);
    }
  }
}, "drainBody");
var middleware_ensure_req_body_drained_default2 = drainBody2;

// ../work/node_modules/wrangler/templates/middleware/middleware-miniflare3-json-error.ts
function reduceError2(e) {
  return {
    name: e?.name,
    message: e?.message ?? String(e),
    stack: e?.stack,
    cause: e?.cause === void 0 ? void 0 : reduceError2(e.cause)
  };
}
__name(reduceError2, "reduceError");
var jsonError2 = /* @__PURE__ */ __name(async (request, env2, _ctx, middlewareCtx) => {
  try {
    return await middlewareCtx.next(request, env2);
  } catch (e) {
    const error3 = reduceError2(e);
    const body2 = JSON.stringify(error3);
    const headers = {
      "Content-Type": "application/json",
      "MF-Experimental-Error-Stack": "true"
    };
    const encoded = encodeURIComponent(body2);
    if (encoded.length <= 8192) {
      headers["MF-Experimental-Error-Stack-Payload"] = encoded;
    }
    return new Response(body2, { status: 500, headers });
  }
}, "jsonError");
var middleware_miniflare3_json_error_default2 = jsonError2;

// .wrangler/tmp/bundle-DPYanj/middleware-insertion-facade.js
var __INTERNAL_WRANGLER_MIDDLEWARE__2 = [
  middleware_ensure_req_body_drained_default2,
  middleware_miniflare3_json_error_default2
];
var middleware_insertion_facade_default2 = pages_dev_pipeline_default;

// ../work/node_modules/wrangler/templates/middleware/common.ts
var __facade_middleware__2 = [];
function __facade_register__2(...args) {
  __facade_middleware__2.push(...args.flat());
}
__name(__facade_register__2, "__facade_register__");
function __facade_invokeChain__2(request, env2, ctx, dispatch, middlewareChain) {
  const [head, ...tail] = middlewareChain;
  const middlewareCtx = {
    dispatch,
    next(newRequest, newEnv) {
      return __facade_invokeChain__2(newRequest, newEnv, ctx, dispatch, tail);
    }
  };
  return head(request, env2, ctx, middlewareCtx);
}
__name(__facade_invokeChain__2, "__facade_invokeChain__");
function __facade_invoke__2(request, env2, ctx, dispatch, finalMiddleware) {
  return __facade_invokeChain__2(request, env2, ctx, dispatch, [
    ...__facade_middleware__2,
    finalMiddleware
  ]);
}
__name(__facade_invoke__2, "__facade_invoke__");

// .wrangler/tmp/bundle-DPYanj/middleware-loader.entry.ts
var __Facade_ScheduledController__2 = class ___Facade_ScheduledController__2 {
  constructor(scheduledTime, cron, noRetry) {
    this.scheduledTime = scheduledTime;
    this.cron = cron;
    this.#noRetry = noRetry;
  }
  scheduledTime;
  cron;
  static {
    __name(this, "__Facade_ScheduledController__");
  }
  #noRetry;
  noRetry() {
    if (!(this instanceof ___Facade_ScheduledController__2)) {
      throw new TypeError("Illegal invocation");
    }
    this.#noRetry();
  }
};
function wrapExportedHandler2(worker) {
  if (__INTERNAL_WRANGLER_MIDDLEWARE__2 === void 0 || __INTERNAL_WRANGLER_MIDDLEWARE__2.length === 0) {
    return worker;
  }
  for (const middleware of __INTERNAL_WRANGLER_MIDDLEWARE__2) {
    __facade_register__2(middleware);
  }
  const fetchDispatcher = /* @__PURE__ */ __name(function(request, env2, ctx) {
    if (worker.fetch === void 0) {
      throw new Error("Handler does not export a fetch() function.");
    }
    return worker.fetch(request, env2, ctx);
  }, "fetchDispatcher");
  return {
    ...worker,
    fetch(request, env2, ctx) {
      const dispatcher = /* @__PURE__ */ __name(function(type, init) {
        if (type === "scheduled" && worker.scheduled !== void 0) {
          const controller = new __Facade_ScheduledController__2(
            Date.now(),
            init.cron ?? "",
            () => {
            }
          );
          return worker.scheduled(controller, env2, ctx);
        }
      }, "dispatcher");
      return __facade_invoke__2(request, env2, ctx, dispatcher, fetchDispatcher);
    }
  };
}
__name(wrapExportedHandler2, "wrapExportedHandler");
function wrapWorkerEntrypoint2(klass) {
  if (__INTERNAL_WRANGLER_MIDDLEWARE__2 === void 0 || __INTERNAL_WRANGLER_MIDDLEWARE__2.length === 0) {
    return klass;
  }
  for (const middleware of __INTERNAL_WRANGLER_MIDDLEWARE__2) {
    __facade_register__2(middleware);
  }
  return class extends klass {
    #fetchDispatcher = /* @__PURE__ */ __name((request, env2, ctx) => {
      this.env = env2;
      this.ctx = ctx;
      if (super.fetch === void 0) {
        throw new Error("Entrypoint class does not define a fetch() function.");
      }
      return super.fetch(request);
    }, "#fetchDispatcher");
    #dispatcher = /* @__PURE__ */ __name((type, init) => {
      if (type === "scheduled" && super.scheduled !== void 0) {
        const controller = new __Facade_ScheduledController__2(
          Date.now(),
          init.cron ?? "",
          () => {
          }
        );
        return super.scheduled(controller);
      }
    }, "#dispatcher");
    fetch(request) {
      return __facade_invoke__2(
        request,
        this.env,
        this.ctx,
        this.#dispatcher,
        this.#fetchDispatcher
      );
    }
  };
}
__name(wrapWorkerEntrypoint2, "wrapWorkerEntrypoint");
var WRAPPED_ENTRY2;
if (typeof middleware_insertion_facade_default2 === "object") {
  WRAPPED_ENTRY2 = wrapExportedHandler2(middleware_insertion_facade_default2);
} else if (typeof middleware_insertion_facade_default2 === "function") {
  WRAPPED_ENTRY2 = wrapWorkerEntrypoint2(middleware_insertion_facade_default2);
}
var middleware_loader_entry_default2 = WRAPPED_ENTRY2;
export {
  __INTERNAL_WRANGLER_MIDDLEWARE__2 as __INTERNAL_WRANGLER_MIDDLEWARE__,
  middleware_loader_entry_default2 as default
};
//# sourceMappingURL=5l08jw2dhmn.js.map
