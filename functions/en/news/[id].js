import { page } from '../../../lib/feed.js';
export const onRequestGet = c => page(c, true, c.params.id);
